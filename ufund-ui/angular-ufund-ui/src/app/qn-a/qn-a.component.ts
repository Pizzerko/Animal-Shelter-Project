import { Component, OnInit } from '@angular/core';
import { QnAService } from '../qna.service';
import { Question } from '../question';

@Component({
  selector: 'app-qn-a',
  standalone: false,
  templateUrl: './qn-a.component.html',
  styleUrls: ['./qn-a.component.css']
})
export class QnAComponent implements OnInit {
  questions: Question[] = [];
  newQuestion: Partial<Question> = { question: '', postedBy: '' };

  constructor(private qnaService: QnAService) {}

  ngOnInit(): void {
    this.fetchQuestions();
  }

  // Fetch all questions
  fetchQuestions(): void {
    this.qnaService.getQuestions().subscribe(
      (data) => {
        this.questions = data;
      },
      (error) => {
        console.error('Error fetching questions:', error);
      }
    );
  }

  // Add a new question
  addQuestion(): void {
    if (!this.newQuestion.question) {
      alert('Please fill in the question field');
      return;
    }

    this.qnaService.addQuestion(this.newQuestion as Question).subscribe(
      () => {
        this.fetchQuestions(); // Refresh the list after adding
        this.newQuestion = { question: '' }; // Reset the form
      },
      (error) => {
        console.error('Error adding question:', error);
      }
    );
  }

  // Update the answer for a question
  updateAnswer(id: number, answer: string): void {
    if (!answer) {
      alert('Please provide an answer.');
      return;
    }

    this.qnaService.updateAnswer(id, answer).subscribe(
      () => {
        this.fetchQuestions(); // Refresh the list after updating
      },
      (error) => {
        console.error('Error updating answer:', error);
      }
    );
  }

  // Delete the answer for a question
  deleteAnswer(id: number): void {
    this.qnaService.deleteAnswer(id).subscribe(
      () => {
        this.fetchQuestions(); // Refresh the list after deleting
      },
      (error) => {
        console.error('Error deleting answer:', error);
      }
    );
  }
}