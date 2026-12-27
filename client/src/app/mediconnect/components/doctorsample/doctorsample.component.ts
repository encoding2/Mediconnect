import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Doctor } from '../../models/Doctor';

@Component({
  selector: 'app-doctorsample',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './doctorsample.component.html',
  styleUrls: ['./doctorsample.component.scss']
})
export class DoctorSampleComponent implements OnInit {
  doctor: Doctor = new Doctor(1, 'Dr. Jane Smith', '9876543210',
    'jane@example.com', 'Cardiology', 15);
  doctorId!: number;

  constructor(private route: ActivatedRoute) {}

  ngOnInit(): void {
    this.route.paramMap.subscribe(params => {
      this.doctorId = Number(params.get('id'));
      console.log('Doctor ID:', this.doctorId);
    });
  }

  logDoctorAttributes(): void {
    this.doctor.logAttributes();
  }
}