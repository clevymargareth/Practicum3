public class DataDosen06 {

    void dataAllDosen(Dosen06[] arrayOfDosen) {
        for (Dosen06 d : arrayOfDosen) {
            d.printInfo();
        }
    }

    void numberOfLecturersPerGender(Dosen06[] arrayOfDosen) {
        int male = 0, female = 0;

        for (Dosen06 d : arrayOfDosen) {
            if (d.gender) male++;
            else female++;
        }

        System.out.println("Male   : " + male);
        System.out.println("Female : " + female);
    }

    void averageAgePerGender(Dosen06[] arrayOfDosen) {
        int totalMale = 0, totalFemale = 0;
        int countMale = 0, countFemale = 0;

        for (Dosen06 d : arrayOfDosen) {
            if (d.gender) {
                totalMale += d.age;
                countMale++;
            } else {
                totalFemale += d.age;
                countFemale++;
            }
        }

        System.out.println("Average Male Age   : " + (countMale == 0 ? 0 : totalMale / countMale));
        System.out.println("Average Female Age : " + (countFemale == 0 ? 0 : totalFemale / countFemale));
    }

    void infoDosenPalingTua(Dosen06[] arrayOfDosen) {
        Dosen06 oldest = arrayOfDosen[0];
        for (Dosen06 d : arrayOfDosen) {
            if (d.age > oldest.age) {
                oldest = d;
            }
        }
        System.out.println("=== OLDEST LECTURER ===");
        oldest.printInfo();
    }

    void infoDosenPalingMuda(Dosen06[] arrayOfDosen) {
        Dosen06 youngest = arrayOfDosen[0];
        for (Dosen06 d : arrayOfDosen) {
            if (d.age < youngest.age) {
                youngest = d;
            }
        }
        System.out.println("=== YOUNGEST LECTURER ===");
        youngest.printInfo();
    }
}