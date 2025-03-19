export interface Need {
    id: number;
    name: string;
    quantity: number;
    cost: number;
    quantityToAdd?: number; // Optional property for adding quantity
  }