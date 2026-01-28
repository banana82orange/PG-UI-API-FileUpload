interface ApiResponse {
  data: {
    data: any[];
    errorMessages: string[];
    hasError: boolean;
  };
  message: string;
  timestamp: string;
}