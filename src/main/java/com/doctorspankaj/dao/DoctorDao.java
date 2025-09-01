package com.doctorspankaj.dao;

import com.doctorspankaj.model.Doctor;

public interface DoctorDao {
    Doctor getByName(String doctorName);
    Doctor getByRegistrationNumber(String regNo);
}



//package com.doctorspankaj.dao;
//
//import com.doctorspankaj.model.Doctor;
//
//public interface DoctorDao {
//    Doctor getByName(String doctorName);
//    Doctor getByRegistrationNumber(String regNo);
//}
//
//
////package com.doctorspankaj.dao;
////
////import com.doctorspankaj.model.Doctor;
////
////public interface DoctorDao {
////    Doctor getByName(String doctorName);
////    Doctor getByRegistrationNumber(String regNo);
////}
////
////
//////    package com.doctorspankaj.dao;
//////
//////    import com.doctorspankaj.model.Doctor;
//////
//////    public interface DoctorDao {
//////        Doctor getByName(String doctorName);
//////        Doctor getByRegistrationNumber(String regNo);
//////    }
//////
//////
