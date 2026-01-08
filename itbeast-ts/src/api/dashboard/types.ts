export interface PerformanceData {
    month: number
    monthLabel: string
    level: number
    levelLabel: string
  }
  
  export interface PerformanceResponse {
    userName: string
    year: number
    performanceData: PerformanceData[]
  }