import { Component, OnInit } from '@angular/core';
import { QnAService } from '../qna.service';
import { Question } from '../question';
import { AuthService } from '../auth.service';

@Component({
  selector: 'app-qn-a',
  standalone: false,
  templateUrl: './qn-a.component.html',
  styleUrls: ['./qn-a.component.css']
})
export class QnAComponent implements OnInit {
  questions: Question[] = [];
  newQuestion: Partial<Question> = { question: '', postedBy: ''};
  username: string | null = null;
  isAdmin: boolean = false;
  tempAnswer: string = '';

  constructor(private qnaService: QnAService, private authService: AuthService) {}

  ngOnInit(): void {
    this.fetchQuestions();
    this.username = this.authService.getCurrentUser();
    console.log('Logged-in username:', this.username);
    this.isAdmin = this.authService.getRole() === 'admin';
  }

  // Fetch all questions
  fetchQuestions(): void {
    this.qnaService.getQuestions().subscribe(
      (data) => {
        this.questions = data.map((question) => ({
          ...question,
          tempAnswer: '' // Add a tempAnswer property to each question
        }));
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
    this.newQuestion.postedBy = this.username || 'Anonymous';
    this.qnaService.addQuestion(this.newQuestion as Question).subscribe(
      () => {
        this.fetchQuestions(); // Refresh the list after adding
        this.newQuestion = { question: '', postedBy: this.username || 'undefined'}; // Reset the form
      },
      (error) => {
        console.error('Error adding question:', error);
      }
    );
  }

  deleteQuestion(id: number): void {
    if (confirm('Are you sure you want to delete this question?')) {
      this.qnaService.deleteQuestion(id).subscribe(
        () => {
          this.fetchQuestions();
        },
        (error) => {
          console.error('Error deleting question:', error);
        }
      );
    }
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
        this.tempAnswer = ''; // Clear the temporary answer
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