package com.practice.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Course {
    public String courseName;
    public int courseCredits;
    public String courseCode;
    public String courseInstructor;
    public String courseTitle;

    


}
