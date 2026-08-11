import { Routes } from '@angular/router';

import { Dashboard } from './components/dashboard/dashboard';
import { Employees } from './components/employees/employees';
import { LeaveTypes } from './components/leave-types/leave-types';
import { LeaveRequests } from './components/leave-requests/leave-requests';
import { LeaveWorkflows } from './components/leave-workflows/leave-workflows';
import { Departments } from './components/departments/departments';

export const routes: Routes = [

  {
    path: '',
    redirectTo: 'dashboard',
    pathMatch: 'full'
  },

  {
    path: 'dashboard',
    component: Dashboard
  },

  {
    path: 'employees',
    component: Employees
  },

  {
    path: 'departments',
    component: Departments
  },

  {
    path: 'leave-types',
    component: LeaveTypes
  },

  {
    path: 'leave-requests',
    component: LeaveRequests
  },

  {
    path: 'leave-workflows',
    component: LeaveWorkflows
  }
];
