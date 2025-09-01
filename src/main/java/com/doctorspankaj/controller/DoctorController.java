package com.doctorspankaj.controller;

import com.doctorspankaj.dao.DoctorDao;
import com.doctorspankaj.model.Doctor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DoctorController {

    @Autowired
    private DoctorDao doctorDao;

    @GetMapping("/doctorsearchform")
    public String showSearchForm() {
        return "doctorsearchform";
    }

    @PostMapping("/searchByName")
    public String searchByName(@RequestParam("doctorName") String doctorName, Model model) {
        Doctor doctor = doctorDao.getByName(doctorName);
        model.addAttribute("doctor", doctor);
        return "doctorDetails";
    }

    @PostMapping("/searchByRegNo")
    public String searchByRegNo(@RequestParam("regNo") String regNo, Model model) {
        Doctor doctor = doctorDao.getByRegistrationNumber(regNo);
        model.addAttribute("doctor", doctor);
        return "doctorDetails";
    }
}


//package com.doctorspankaj.controller;
//
//import com.doctorspankaj.dao.DoctorDao;
//import com.doctorspankaj.model.Doctor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//public class DoctorController {
//
//    @Autowired
//    private DoctorDao doctorDao;
//
//    @GetMapping("/doctorsearchform")
//    public String showForm() {
//        return "doctorsearchform";
//    }
//
//    @PostMapping("/doctorsearch")
//    public String searchDoctor(@RequestParam("searchType") String searchType,
//                               @RequestParam("searchValue") String searchValue,
//                               Model model) {
//        Doctor doctor = null;
//        if ("name".equalsIgnoreCase(searchType)) {
//            doctor = doctorDao.getByName(searchValue);
//        } else if ("regno".equalsIgnoreCase(searchType)) {
//            doctor = doctorDao.getByRegistrationNumber(searchValue);
//        }
//
//        if (doctor != null) {
//            model.addAttribute("doctor", doctor);
//            return "doctorresult";
//        } else {
//            model.addAttribute("error", "Doctor not found!");
//            return "doctorsearchform";
//        }
//    }
//}
//
//
//
////    package com.doctorspankaj.controller;
////
////    import com.doctorspankaj.dao.DoctorDao;
////    import com.doctorspankaj.model.Doctor;
////    import org.springframework.beans.factory.annotation.Autowired;
////    import org.springframework.stereotype.Controller;
////    import org.springframework.ui.Model;
////    import org.springframework.util.StringUtils;
////    import org.springframework.web.bind.annotation.*;
////
////    @Controller
////    public class DoctorController {
////
////        @Autowired
////        private DoctorDao doctorDao;
////
////        Doctor d1 = doctorDao.getByName("Pankaj");
////        Doctor d2 = doctorDao.getByRegistrationNumber("12345");
////
////        // Landing link -> search form
////        @GetMapping("/doctorsearchform")
////        public String searchForm(Model model) {
////            model.addAttribute("doctor", new Doctor());  // <-- add this line
////            return "doctorsearchform";
////        }
////
////
////        // Handle search by name OR registration number
////        @PostMapping("/checkDoctorsOnline")
////        public String checkDoctorsOnline(@ModelAttribute("doctor") Doctor doctor, Model model) {
////            Doctor result = null;
////
////            if (StringUtils.hasText(doctor.getDoctorName())) {
////                result = doctorDao.getByName(doctor.getDoctorName().trim());
////            } else if (StringUtils.hasText(doctor.getDoctorRegistrationNumber())) {
////                result = doctorDao.getByRegistrationNumber(doctor.getDoctorRegistrationNumber().trim());
////            }
////
////            if (result == null) {
////                result = new Doctor();
////                result.setDoctorName("Not found");
////                result.setDoctorRegistrationNumber("Not available Online");
////                result.setQualification("-");
////                result.setGender("-");
////            }
////
////            model.addAttribute("doctor", result);
////            return "doctorDetails";  // show doctor details JSP
////        }
////
////    }
