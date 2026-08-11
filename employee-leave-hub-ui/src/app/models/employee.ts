export interface Employee {
  emplId?: number;
  name: string;
  email: string;
  password?: string;
  role: string;
  departmentName?: string;
  department: {
    deptId: number;
    departmentName?: string;
  };
  annualLeaveDays: number;
  availableLeaveDays: number;
}
