export interface Question {
    id: number;
    question: string;
    postedBy: string;
    answer: string;
    tempAnswer?: string;
}