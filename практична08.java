package semester1.practice08;

import java.util.Arrays;
import java.util.Locale;

public class Practice08 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        // 1
        {
            Student st = new Student("Валентин", 1, 88.5);
            st.setCourse(10);
            st.setGpa(150.0);
            System.out.println("1. " + st);
        }

        // 2
        {
            Product p = new Product("A-101", "Монітор", 6499.50, 4);
            System.out.println("2. " + p);
        }

        // 3
        {
            Circle c = new Circle(-5.0);
            c.setRadius(3.0);
            System.out.println("3. " + c);
        }

        // 4
        {
            CardWallet wallet = new CardWallet("4149000011114589", "1234", 12500.0);
            wallet.changePin("1234", "5678");
            System.out.println("4. " + wallet);
        }

        // 5
        {
            SensorNode s = new SensorNode("TEMP-01", 22.0, -0.5);
            System.out.println("5. " + s);
        }

        // 6
        {
            double[] temps = {10.0, 12.5, 14.0, 11.5};
            WeatherDay day = new WeatherDay("2026-11-05", temps);
            temps[0] = 99.9;
            System.out.println("6. " + day);
        }

        // 7
        {
            IntRange r = new IntRange(20, 5);
            System.out.println("7. " + r + ", contains(12)=" + r.contains(12));
        }

        // 8
        {
            InvoiceItem item = new InvoiceItem("SSD NVMe 1TB", 2, 2500.0, 10.0);
            System.out.println("Позиція чека: " + item);
        }

        // 9
        {
            Employee emp = new Employee("Ігор", 35000.0);
            Developer dev = new Developer("Валентин", 45000.0, "Java");
            System.out.println("9. " + emp);
            System.out.println("9. " + dev);
        }

        // 10
        {
            Dog dog = new Dog("Рекс", 4, 28.5, "Вівчарка");
            Cat cat = new Cat("Мурчик", 2, 4.2, true);
            System.out.println("10. " + dog + " -> " + dog.fetchStick());
            System.out.println("10. " + cat + " -> " + cat.purr());
        }

        // 11
        {
            PassengerCar car = new PassengerCar("Toyota", 200, 50.0, 5);
            CargoTruck truck = new CargoTruck("MAN", 120, 400.0, 18.0);
            System.out.println("11. " + car);
            System.out.println("11. " + truck + ", fuel/100km=" + String.format("%.2f", truck.getLoadedFuelConsumptionPer100Km()));
        }

        // 12
        {
            Rectangle rect = new Rectangle(4.0, 5.0);
            Box3D box = new Box3D(4.0, 5.0, 3.0);
            System.out.println("12. " + rect);
            System.out.println("12. " + box);
        }

        // 13
        {
            UniversityStudent us = new UniversityStudent("Олена Коваль", 2008, "KB-21", "CS", 2000);
            Professor prof = new Professor("Петро Іваненко", 1975, "PhD", 42);
            System.out.println("13. " + us + ", age=" + us.getAge(2026));
            System.out.println("13. " + prof + ", age=" + prof.getAge(2026));
        }

        // 14
        {
            Smartphone s1 = new Smartphone("Apple", 42000.0, 256, true);
            Smartphone s2 = new Smartphone("Samsung", 18000.0, 128);
            Smartphone s3 = new Smartphone("Xiaomi");
            System.out.println("14. " + s1);
            System.out.println("14. " + s2);
            System.out.println("14. " + s3);
        }

        // 15
        {
            PrintedBook pb = new PrintedBook("Clean Code", "Robert Martin", 2008, 464, "Hardcover");
            AudioBook ab = new AudioBook("Dune", "Frank Herbert", 1965, 1265, "Scott Brick");
            System.out.println("15. " + pb);
            System.out.println("15. " + ab);
        }

        // 16
        {
            Gamer g = new Gamer("NoobMaster", 1200);
            ProEsportsPlayer pro = new ProEsportsPlayer("Miracle", 15000, "OG", 2500000.0, 5);
            System.out.println("16. " + g);
            System.out.println("16. " + pro);
        }

        // 17
        {
            Manager mgr = new Manager("Анна", 50000.0, 12000.0);
            SalesPerson sp = new SalesPerson("Олег", 25000.0, 200000.0, 5.0);
            System.out.println("17. " + mgr);
            System.out.println("17. " + sp);
        }

        // 18
        {
            InternationalTransfer tr = new InternationalTransfer(1000.0, "DE");
            System.out.println("18. " + tr);
        }

        // 19
        {
            StudentTicket stTicket = new StudentTicket("Concert", 800.0, "ST-991");
            VipTicket vipTicket = new VipTicket("Concert", 800.0, true, 500.0);
            System.out.println("19. " + stTicket);
            System.out.println("19. " + vipTicket);
        }

        // 20
        {
            EnchantedSword sword = new EnchantedSword("Frostmourne", 45, "Frost", 15, 3);
            System.out.println("20. " + sword);
        }

        // 21
        {
            FragileParcel parcel = new FragileParcel("TRK-555", 2.5, true, 4000.0);
            System.out.println("21. " + parcel);
        }

        // 22
        {
            EcoHeater heater = new EcoHeater("HeatPro-2000", 2000.0, true);
            System.out.println("22. " + heater + ", 10h=" + String.format("%.2f kWh", heater.getDailyConsumptionKWh(10)));
        }

        // 23
        {
            Point2D p2 = new Point2D(3.0, 4.0);
            Point3D p3 = new Point3D(2.0, 3.0, 6.0);
            System.out.println("23. " + p2 + " dist=" + String.format("%.2f", p2.distanceToOrigin()));
            System.out.println("23. " + p3 + " dist=" + String.format("%.2f", p3.distanceToOrigin()));
        }

        // 24
        {
            LatteWithAddons latte = new LatteWithAddons("Medium", 350, 75.0, "Oat", 2);
            System.out.println("24. " + latte);
        }

        // 25
        {
            AlchemistHero alch = new AlchemistHero("Alchemist", 600, 25, 18);
            System.out.println("25. " + alch + " -> " + alch.chemicalRage());
        }

        // 26
        {
            ElectricCar ev = new ElectricCar("Tesla", 2025, 450, 4, 82.0, 520);
            System.out.println("26. " + ev);
        }

        // 27
        {
            CashbackPlatinumCard card = new CashbackPlatinumCard("Валентин", 10000.0, 5000.0, 2.5);
            card.pay(2000.0);
            System.out.println("27. " + card);
        }

        // 28
        {
            CustomTerminal term = new CustomTerminal();
            System.out.println("28. " + term.getWelcomeBanner() + " | " + term.generateAuthHash("admin"));
        }

        // 29
        {
            ImmutableServerCredentials creds = new ImmutableServerCredentials("api.example.com", 8443, "super-secret-key");
            System.out.println("29. " + creds);
        }

        // 30
        {
            Cube3D cube = new Cube3D(3.0);
            System.out.println("30. " + cube);
        }

        // 31
        {
            PostgraduateStudent pg = new PostgraduateStudent(101, "pg@uni.ua", "AI-1", 92.5, "Neural Architectures", "Dr. Koval");
            System.out.println("31. " + pg + ", eligible=" + pg.canDefendThesis());
        }

        // 32
        {
            ControlledSubstance med = new ControlledSubstance("Analgesic-X", 350.0, false, "LIC-777", 21);
            System.out.println("32. " + med + ", canSell=" + med.canSell(true));
        }

        // 33
        {
            ArithmeticProgression ap = new ArithmeticProgression(2.0, 3.0);
            GeometricProgression gp = new GeometricProgression(2.0, 3.0);
            System.out.println("33. " + ap);
            System.out.println("33. " + gp);
        }

        // 34
        {
            WeightedGradeSheet wgs = new WeightedGradeSheet("Валентин", new int[]{80, 90, 100}, new double[]{1.0, 2.0, 3.0});
            System.out.println("34. " + wgs);
        }

        // 35
        {
            QuadraticFunction qf = new QuadraticFunction(1.0, -4.0, 3.0);
            System.out.println("35. " + qf + ", f(2)=" + qf.evaluate(2.0) + ", x0=" + qf.getVertexX());
        }

        // 36
        {
            DiscountedWarehouseItem dwi = new DiscountedWarehouseItem("Headphones", 15, new double[]{1200.0, 1300.0, 1250.0}, "Clearance", 20.0);
            System.out.println("36. " + dwi + ", saleVal=" + String.format("%.2f", dwi.getSaleValueAtAvgCost()));
        }

        // 37
        {
            VipCinemaHall hall = new VipCinemaHall("Hall 1", 3, 4, 150.0, 50.0);
            hall.bookSeat(0, 0);
            hall.bookSeat(2, 3);
            System.out.println("37. Revenue=" + String.format("%.2f", hall.calculateRevenue()) + "\n" + hall);
        }

        // 38
        {
            TeamLead lead = new TeamLead("Олексій", 80000.0, "Java/Kotlin", 4);
            lead.addTeamMember(new Developer("Валентин", 45000.0, "Java"));
            lead.addTeamMember(new Developer("Марія", 50000.0, "TypeScript"));
            System.out.println("38. " + lead);
        }

        // 39
        {
            ShieldedPaladin pal = new ShieldedPaladin("Arthas", 100, 10, 40);
            pal.takeDamage(30);
            pal.takeDamage(50);
            System.out.println("39. " + pal);
        }

        // 40
        {
            System.out.println("40. Practice08 all tasks executed.");
        }
    }
}

// 1
class Student {
    private String name;
    private int course;
    private double gpa;

    public Student(String name, int course, double gpa) {
        this.name = name;
        setCourse(course);
        setGpa(gpa);
    }

    public String getName() {
        return name;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = (course >= 1 && course <= 6) ? course : 1;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = (gpa >= 0.0 && gpa <= 100.0) ? gpa : 60.0;
    }

    @Override
    public String toString() {
        return String.format("Student{name='%s', course=%d, gpa=%.1f}", name, course, gpa);
    }
}

// 2
class Product {
    private String sku;
    private String title;
    private double price;
    private int stock;

    public Product(String sku, String title, double price, int stock) {
        this.sku = sku;
        this.title = title;
        setPrice(price);
        setStock(stock);
    }

    public void setPrice(double price) {
        this.price = Math.max(0.0, price);
    }

    public void setStock(int stock) {
        this.stock = Math.max(0, stock);
    }

    public double getTotalCost() {
        return price * stock;
    }

    @Override
    public String toString() {
        return String.format("[SKU: %s] %s | Ціна: %.2f грн | Залишок: %d шт. | Разом: %.2f грн",
                sku, title, price, stock, getTotalCost());
    }
}

// 3
class Circle {
    private double radius;

    public Circle(double radius) {
        setRadius(radius);
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = (radius > 0.0) ? radius : 1.0;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getCircumference() {
        return 2.0 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return String.format("Circle{r=%.2f, S=%.2f, C=%.2f}", radius, getArea(), getCircumference());
    }
}

// 4
class CardWallet {
    private String cardNumber;
    private String pinCode;
    private double balance;

    public CardWallet(String cardNumber, String pinCode, double balance) {
        this.cardNumber = cardNumber;
        this.pinCode = pinCode;
        this.balance = Math.max(0.0, balance);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (pinCode != null && pinCode.equals(oldPin) && newPin != null && !newPin.isBlank()) {
            this.pinCode = newPin;
            return true;
        }
        return false;
    }

    private String maskedCard() {
        if (cardNumber == null || cardNumber.length() < 4) return "****";
        String last4 = cardNumber.substring(cardNumber.length() - 4);
        return "**** **** **** " + last4;
    }

    @Override
    public String toString() {
        return String.format("CardWallet{card='%s', balance=%.2f UAH}", maskedCard(), balance);
    }
}

// 5
class SensorNode {
    private String sensorId;
    protected double calibrationOffset;
    private double rawValue;

    public SensorNode(String sensorId, double rawValue, double calibrationOffset) {
        this.sensorId = sensorId;
        this.rawValue = rawValue;
        this.calibrationOffset = calibrationOffset;
    }

    public String getSensorId() {
        return sensorId;
    }

    public double getCalibratedValue() {
        return rawValue + calibrationOffset;
    }

    @Override
    public String toString() {
        return String.format("SensorNode{id='%s', raw=%.2f, calibrated=%.2f}", sensorId, rawValue, getCalibratedValue());
    }
}

// 6
class WeatherDay {
    private String date;
    private double[] hourlyTemps;

    public WeatherDay(String date, double[] hourlyTemps) {
        this.date = date;
        if (hourlyTemps == null || hourlyTemps.length == 0) {
            this.hourlyTemps = new double[]{0.0};
        } else {
            this.hourlyTemps = new double[hourlyTemps.length];
            for (int i = 0; i < hourlyTemps.length; i++) {
                this.hourlyTemps[i] = hourlyTemps[i];
            }
        }
    }

    public double getMinTemp() {
        double min = hourlyTemps[0];
        for (double t : hourlyTemps) if (t < min) min = t;
        return min;
    }

    public double getMaxTemp() {
        double max = hourlyTemps[0];
        for (double t : hourlyTemps) if (t > max) max = t;
        return max;
    }

    public double getAverageTemp() {
        double sum = 0.0;
        for (double t : hourlyTemps) sum += t;
        return sum / hourlyTemps.length;
    }

    @Override
    public String toString() {
        return String.format("WeatherDay{date='%s', temps=%s, avg=%.2f}", date, Arrays.toString(hourlyTemps), getAverageTemp());
    }
}

// 7
class IntRange {
    private int min;
    private int max;

    public IntRange(int min, int max) {
        setBounds(min, max);
    }

    public void setBounds(int min, int max) {
        if (min > max) {
            this.min = max;
            this.max = min;
        } else {
            this.min = min;
            this.max = max;
        }
    }

    public boolean contains(int value) {
        return value >= min && value <= max;
    }

    public int getLength() {
        return max - min;
    }

    @Override
    public String toString() {
        return String.format("[%d .. %d] (довжина: %d)", min, max, getLength());
    }
}

// 8
class InvoiceItem {
    private String description;
    private int quantity;
    private double unitPrice;
    private double discountPercent;

    public InvoiceItem(String description, int quantity, double unitPrice, double discountPercent) {
        this.description = description;
        this.quantity = Math.max(1, quantity);
        this.unitPrice = Math.max(0.0, unitPrice);
        this.discountPercent = Math.max(0.0, Math.min(50.0, discountPercent));
    }

    public double getFinalAmount() {
        double gross = quantity * unitPrice;
        return gross * (1.0 - discountPercent / 100.0);
    }

    @Override
    public String toString() {
        return String.format("%s x%d (%.2f, -%.0f%%) = %.2f грн", description, quantity, unitPrice, discountPercent, getFinalAmount());
    }
}

// 9, 38
class Employee {
    private String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = Math.max(0.0, salary);
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return String.format("Employee{name='%s', salary=%.2f}", name, salary);
    }
}

class Developer extends Employee {
    private String programmingLanguage;

    public Developer(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    @Override
    public String toString() {
        return String.format("Developer{%s, lang='%s'}", super.toString(), programmingLanguage);
    }
}

// 10
class Animal {
    private String name;
    private int age;
    private double weight;

    public Animal(String name, int age, double weight) {
        this.name = name;
        this.age = Math.max(0, age);
        this.weight = Math.max(0.0, weight);
    }

    @Override
    public String toString() {
        return String.format("Animal{name='%s', age=%d, weight=%.1f}", name, age, weight);
    }
}

class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, double weight, String breed) {
        super(name, age, weight);
        this.breed = breed;
    }

    public String fetchStick() {
        return "Fetched stick!";
    }

    @Override
    public String toString() {
        return String.format("Dog{%s, breed='%s'}", super.toString(), breed);
    }
}

class Cat extends Animal {
    private boolean isIndoor;

    public Cat(String name, int age, double weight, boolean isIndoor) {
        super(name, age, weight);
        this.isIndoor = isIndoor;
    }

    public String purr() {
        return "Purrrrr";
    }

    @Override
    public String toString() {
        return String.format("Cat{%s, indoor=%s}", super.toString(), isIndoor);
    }
}

// 11
class Vehicle {
    protected String brand;
    protected int maxSpeed;
    protected double fuelTankCapacity;

    public Vehicle(String brand, int maxSpeed, double fuelTankCapacity) {
        this.brand = brand;
        this.maxSpeed = maxSpeed;
        this.fuelTankCapacity = fuelTankCapacity;
    }

    @Override
    public String toString() {
        return String.format("Vehicle{brand='%s', maxSpeed=%d, tank=%.1fL}", brand, maxSpeed, fuelTankCapacity);
    }
}

class PassengerCar extends Vehicle {
    private int passengerSeats;

    public PassengerCar(String brand, int maxSpeed, double fuelTankCapacity, int passengerSeats) {
        super(brand, maxSpeed, fuelTankCapacity);
        this.passengerSeats = passengerSeats;
    }

    @Override
    public String toString() {
        return String.format("PassengerCar{%s, seats=%d}", super.toString(), passengerSeats);
    }
}

class CargoTruck extends Vehicle {
    private double maxLoadTons;

    public CargoTruck(String brand, int maxSpeed, double fuelTankCapacity, double maxLoadTons) {
        super(brand, maxSpeed, fuelTankCapacity);
        this.maxLoadTons = maxLoadTons;
    }

    public double getLoadedFuelConsumptionPer100Km() {
        return 22.0 + maxLoadTons * 1.1;
    }

    @Override
    public String toString() {
        return String.format("CargoTruck{%s, load=%.1ft}", super.toString(), maxLoadTons);
    }
}

// 12
class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = Math.max(0.0, width);
        this.height = Math.max(0.0, height);
    }

    public double getArea() {
        return width * height;
    }

    @Override
    public String toString() {
        return String.format("Rectangle{w=%.2f, h=%.2f, S=%.2f}", width, height, getArea());
    }
}

class Box3D extends Rectangle {
    private double depth;

    public Box3D(double width, double height, double depth) {
        super(width, height);
        this.depth = Math.max(0.0, depth);
    }

    public double getVolume() {
        return super.getArea() * depth;
    }

    @Override
    public String toString() {
        return String.format("Box3D{%s, d=%.2f, V=%.2f}", super.toString(), depth, getVolume());
    }
}

// 13
class Person {
    private String fullName;
    private int birthYear;

    public Person(String fullName, int birthYear) {
        this.fullName = fullName;
        this.birthYear = birthYear;
    }

    public int getAge(int currentYear) {
        return Math.max(0, currentYear - birthYear);
    }

    @Override
    public String toString() {
        return String.format("Person{name='%s', born=%d}", fullName, birthYear);
    }
}

class UniversityStudent extends Person {
    private String studentId;
    private String major;
    private int scholarship;

    public UniversityStudent(String fullName, int birthYear, String studentId, String major, int scholarship) {
        super(fullName, birthYear);
        this.studentId = studentId;
        this.major = major;
        this.scholarship = scholarship;
    }

    @Override
    public String toString() {
        return String.format("UniversityStudent{%s, id='%s', major='%s', stip=%d}", super.toString(), studentId, major, scholarship);
    }
}

class Professor extends Person {
    private String academicTitle;
    private int publicationsCount;

    public Professor(String fullName, int birthYear, String academicTitle, int publicationsCount) {
        super(fullName, birthYear);
        this.academicTitle = academicTitle;
        this.publicationsCount = publicationsCount;
    }

    @Override
    public String toString() {
        return String.format("Professor{%s, title='%s', pubs=%d}", super.toString(), academicTitle, publicationsCount);
    }
}

// 14
class Gadget {
    private String brand;
    private double price;

    public Gadget(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("Gadget{brand='%s', price=%.2f}", brand, price);
    }
}

class Smartphone extends Gadget {
    private int memoryGb;
    private boolean has5G;

    public Smartphone(String brand, double price, int memoryGb, boolean has5G) {
        super(brand, price);
        this.memoryGb = memoryGb;
        this.has5G = has5G;
    }

    public Smartphone(String brand, double price, int memoryGb) {
        this(brand, price, memoryGb, true);
    }

    public Smartphone(String brand) {
        this(brand, 9999.0, 128, false);
    }

    @Override
    public String toString() {
        return String.format("Smartphone{%s, %dGB, 5G=%s}", super.toString(), memoryGb, has5G);
    }
}

// 15
class Publication {
    private String title;
    private String author;
    private int releaseYear;

    public Publication(String title, String author, int releaseYear) {
        this.title = title;
        this.author = author;
        this.releaseYear = releaseYear;
    }

    @Override
    public String toString() {
        return String.format("Publication{'%s' by %s (%d)}", title, author, releaseYear);
    }
}

class PrintedBook extends Publication {
    private int pageCount;
    private String coverType;

    public PrintedBook(String title, String author, int releaseYear, int pageCount, String coverType) {
        super(title, author, releaseYear);
        this.pageCount = pageCount;
        this.coverType = coverType;
    }

    @Override
    public String toString() {
        return String.format("PrintedBook{%s, pages=%d, cover=%s}", super.toString(), pageCount, coverType);
    }
}

class AudioBook extends Publication {
    private int durationMinutes;
    private String narrator;

    public AudioBook(String title, String author, int releaseYear, int durationMinutes, String narrator) {
        super(title, author, releaseYear);
        this.durationMinutes = durationMinutes;
        this.narrator = narrator;
    }

    private String formatDuration() {
        return (durationMinutes / 60) + " год " + (durationMinutes % 60) + " хв";
    }

    @Override
    public String toString() {
        return String.format("AudioBook{%s, time=%s, narrator=%s}", super.toString(), formatDuration(), narrator);
    }
}

// 16
class Gamer {
    private String nickname;
    private int hoursPlayed;

    public Gamer(String nickname, int hoursPlayed) {
        this.nickname = nickname;
        this.hoursPlayed = hoursPlayed;
    }

    @Override
    public String toString() {
        return String.format("Gamer{nick='%s', hours=%d}", nickname, hoursPlayed);
    }
}

class ProEsportsPlayer extends Gamer {
    private String teamName;
    private double prizeMoneyUSD;
    private int tournamentsWon;

    public ProEsportsPlayer(String nickname, int hoursPlayed, String teamName, double prizeMoneyUSD, int tournamentsWon) {
        super(nickname, hoursPlayed);
        this.teamName = teamName;
        this.prizeMoneyUSD = prizeMoneyUSD;
        this.tournamentsWon = tournamentsWon;
    }

    public double getAveragePrizePerWin() {
        return tournamentsWon > 0 ? prizeMoneyUSD / tournamentsWon : 0.0;
    }

    @Override
    public String toString() {
        return String.format("ProEsportsPlayer{%s, team='%s', prize=%.2f, avgWin=%.2f}",
                super.toString(), teamName, prizeMoneyUSD, getAveragePrizePerWin());
    }
}

// 17
class StaffMember {
    private String name;
    private double baseSalary;

    public StaffMember(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculateMonthlyPay() {
        return baseSalary;
    }

    @Override
    public String toString() {
        return String.format("Staff{name='%s', base=%.2f, pay=%.2f}", name, baseSalary, calculateMonthlyPay());
    }
}

class Manager extends StaffMember {
    private double teamBonus;

    public Manager(String name, double baseSalary, double teamBonus) {
        super(name, baseSalary);
        this.teamBonus = teamBonus;
    }

    @Override
    public double calculateMonthlyPay() {
        return super.calculateMonthlyPay() + teamBonus;
    }

    @Override
    public String toString() {
        return String.format("Manager{%s, bonus=%.2f}", super.toString(), teamBonus);
    }
}

class SalesPerson extends StaffMember {
    private double salesVolume;
    private double commissionRate;

    public SalesPerson(String name, double baseSalary, double salesVolume, double commissionRate) {
        super(name, baseSalary);
        this.salesVolume = salesVolume;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculateMonthlyPay() {
        return super.calculateMonthlyPay() + salesVolume * (commissionRate / 100.0);
    }

    @Override
    public String toString() {
        return String.format("SalesPerson{%s, sales=%.2f}", super.toString(), salesVolume);
    }
}

// 18
class StandardTransfer {
    protected double amount;

    public StandardTransfer(double amount) {
        this.amount = amount;
    }

    public double getFee() {
        return amount * 0.01;
    }

    public double getTotalWithFee() {
        return amount + getFee();
    }

    @Override
    public String toString() {
        return String.format("Transfer{amt=%.2f, fee=%.2f, total=%.2f}", amount, getFee(), getTotalWithFee());
    }
}

class InternationalTransfer extends StandardTransfer {
    private String countryCode;
    private static final double SWIFT_FEE = 15.0;

    public InternationalTransfer(double amount, String countryCode) {
        super(amount);
        this.countryCode = countryCode;
    }

    @Override
    public double getFee() {
        return super.getFee() * 2.0 + SWIFT_FEE;
    }

    @Override
    public String toString() {
        return String.format("IntlTransfer{%s, to=%s}", super.toString(), countryCode);
    }
}

// 19
class Ticket {
    private String eventName;
    private double basePrice;

    public Ticket(String eventName, double basePrice) {
        this.eventName = eventName;
        this.basePrice = basePrice;
    }

    public double getFinalPrice() {
        return basePrice;
    }

    @Override
    public String toString() {
        return String.format("Ticket{event='%s', base=%.2f, final=%.2f}", eventName, basePrice, getFinalPrice());
    }
}

class StudentTicket extends Ticket {
    private String studentCardNumber;

    public StudentTicket(String eventName, double basePrice, String studentCardNumber) {
        super(eventName, basePrice);
        this.studentCardNumber = studentCardNumber;
    }

    @Override
    public double getFinalPrice() {
        return super.getFinalPrice() * 0.5;
    }

    @Override
    public String toString() {
        return String.format("StudentTicket{%s, card='%s'}", super.toString(), studentCardNumber);
    }
}

class VipTicket extends Ticket {
    private boolean includesBackstage;
    private double loungeFee;

    public VipTicket(String eventName, double basePrice, boolean includesBackstage, double loungeFee) {
        super(eventName, basePrice);
        this.includesBackstage = includesBackstage;
        this.loungeFee = loungeFee;
    }

    @Override
    public double getFinalPrice() {
        return super.getFinalPrice() + loungeFee;
    }

    @Override
    public String toString() {
        return String.format("VipTicket{%s, backstage=%s}", super.toString(), includesBackstage);
    }
}

// 20
class Weapon {
    private String title;
    private int baseDamage;

    public Weapon(String title, int baseDamage) {
        this.title = title;
        this.baseDamage = baseDamage;
    }

    public int calculateDamage() {
        return baseDamage;
    }

    @Override
    public String toString() {
        return String.format("Weapon{'%s', phys=%d, total=%d}", title, baseDamage, calculateDamage());
    }
}

class EnchantedSword extends Weapon {
    private String element;
    private int magicPower;
    private int enchantmentLevel;

    public EnchantedSword(String title, int baseDamage, String element, int magicPower, int enchantmentLevel) {
        super(title, baseDamage);
        this.element = element;
        this.magicPower = magicPower;
        this.enchantmentLevel = enchantmentLevel;
    }

    @Override
    public int calculateDamage() {
        return super.calculateDamage() + magicPower * enchantmentLevel;
    }

    @Override
    public String toString() {
        return String.format("EnchantedSword{%s, elem=%s, magic=%d}", super.toString(), element, magicPower * enchantmentLevel);
    }
}

// 21
class Parcel {
    private String trackingCode;
    private double weightKg;

    public Parcel(String trackingCode, double weightKg) {
        this.trackingCode = trackingCode;
        this.weightKg = weightKg;
    }

    public double calculateShippingCost() {
        return 50.0 + weightKg * 12.0;
    }

    @Override
    public String toString() {
        return String.format("Parcel{code='%s', %.1fkg, cost=%.2f}", trackingCode, weightKg, calculateShippingCost());
    }
}

class FragileParcel extends Parcel {
    private boolean requiresWoodenBox;
    private double insuranceValue;

    public FragileParcel(String trackingCode, double weightKg, boolean requiresWoodenBox, double insuranceValue) {
        super(trackingCode, weightKg);
        this.requiresWoodenBox = requiresWoodenBox;
        this.insuranceValue = insuranceValue;
    }

    @Override
    public double calculateShippingCost() {
        double cost = super.calculateShippingCost() + insuranceValue * 0.015;
        if (requiresWoodenBox) cost += 120.0;
        return cost;
    }

    @Override
    public String toString() {
        return String.format("FragileParcel{%s, box=%s}", super.toString(), requiresWoodenBox);
    }
}

// 22
class Appliance {
    private String model;
    private double powerWatts;

    public Appliance(String model, double powerWatts) {
        this.model = model;
        this.powerWatts = powerWatts;
    }

    public double getDailyConsumptionKWh(int hours) {
        return (powerWatts * hours) / 1000.0;
    }

    @Override
    public String toString() {
        return String.format("Appliance{model='%s', %.0fW}", model, powerWatts);
    }
}

class EcoHeater extends Appliance {
    private boolean ecoModeActive;

    public EcoHeater(String model, double powerWatts, boolean ecoModeActive) {
        super(model, powerWatts);
        this.ecoModeActive = ecoModeActive;
    }

    @Override
    public double getDailyConsumptionKWh(int hours) {
        double base = super.getDailyConsumptionKWh(hours);
        return ecoModeActive ? base * 0.75 : base;
    }

    @Override
    public String toString() {
        return String.format("EcoHeater{%s, eco=%s}", super.toString(), ecoModeActive);
    }
}

// 23
class Point2D {
    private double x;
    private double y;

    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double distanceToOrigin() {
        return Math.hypot(x, y);
    }

    @Override
    public String toString() {
        return String.format("(%.1f; %.1f)", x, y);
    }
}

class Point3D extends Point2D {
    private double z;

    public Point3D(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

    @Override
    public double distanceToOrigin() {
        return Math.sqrt(Math.pow(super.distanceToOrigin(), 2) + z * z);
    }

    @Override
    public String toString() {
        return String.format("(%.1f; %.1f; %.1f)", getX(), getY(), z);
    }
}

// 24
class Coffee {
    private String roastType;
    private int volumeMl;
    private double basePrice;

    public Coffee(String roastType, int volumeMl, double basePrice) {
        this.roastType = roastType;
        this.volumeMl = volumeMl;
        this.basePrice = basePrice;
    }

    public double getPrice() {
        return basePrice;
    }

    public int getCalories() {
        return 5;
    }

    @Override
    public String toString() {
        return String.format("Coffee{%s, %dml, %.2f грн, %d kcal}", roastType, volumeMl, getPrice(), getCalories());
    }
}

class LatteWithAddons extends Coffee {
    private String milkType;
    private int syrupPumps;

    public LatteWithAddons(String roastType, int volumeMl, double basePrice, String milkType, int syrupPumps) {
        super(roastType, volumeMl, basePrice);
        this.milkType = milkType;
        this.syrupPumps = syrupPumps;
    }

    @Override
    public double getPrice() {
        double p = super.getPrice() + syrupPumps * 12.0;
        if ("Oat".equalsIgnoreCase(milkType) || "Soy".equalsIgnoreCase(milkType)) {
            p += 20.0;
        }
        return p;
    }

    @Override
    public int getCalories() {
        return super.getCalories() + 110 + syrupPumps * 25;
    }

    @Override
    public String toString() {
        return String.format("Latte{%s, milk=%s, pumps=%d}", super.toString(), milkType, syrupPumps);
    }
}

// 25
class DotaHero {
    private String name;
    private String primaryAttribute;
    private int baseHp;

    public DotaHero(String name, String primaryAttribute, int baseHp) {
        this.name = name;
        this.primaryAttribute = primaryAttribute;
        this.baseHp = baseHp;
    }

    public int getMaxHp() {
        return baseHp;
    }

    @Override
    public String toString() {
        return String.format("DotaHero{name='%s', attr=%s, hp=%d}", name, primaryAttribute, getMaxHp());
    }
}

class StrengthHero extends DotaHero {
    private int strength;

    public StrengthHero(String name, int baseHp, int strength) {
        super(name, "STR", baseHp);
        this.strength = strength;
    }

    @Override
    public int getMaxHp() {
        return super.getMaxHp() + strength * 22;
    }

    @Override
    public String toString() {
        return String.format("StrengthHero{%s, str=%d}", super.toString(), strength);
    }
}

class AlchemistHero extends StrengthHero {
    private int greevilsGreedBonusGold;

    public AlchemistHero(String name, int baseHp, int strength, int greevilsGreedBonusGold) {
        super(name, baseHp, strength);
        this.greevilsGreedBonusGold = greevilsGreedBonusGold;
    }

    public String chemicalRage() {
        return "Chemical Rage activated!";
    }

    @Override
    public String toString() {
        return String.format("AlchemistHero{%s, greed=+%d}", super.toString(), greevilsGreedBonusGold);
    }
}

// 26
class BaseVehicle {
    private String brand;
    private int year;

    public BaseVehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    @Override
    public String toString() {
        return String.format("BaseVehicle{brand='%s', year=%d}", brand, year);
    }
}

class MotorCar extends BaseVehicle {
    private int horsePower;
    private int doorsCount;

    public MotorCar(String brand, int year, int horsePower, int doorsCount) {
        super(brand, year);
        this.horsePower = horsePower;
        this.doorsCount = doorsCount;
    }

    @Override
    public String toString() {
        return String.format("MotorCar{%s, hp=%d, doors=%d}", super.toString(), horsePower, doorsCount);
    }
}

class ElectricCar extends MotorCar {
    private double batteryCapacityKWh;
    private int rangeKm;

    public ElectricCar(String brand, int year, int horsePower, int doorsCount, double batteryCapacityKWh, int rangeKm) {
        super(brand, year, horsePower, doorsCount);
        this.batteryCapacityKWh = batteryCapacityKWh;
        this.rangeKm = rangeKm;
    }

    @Override
    public String toString() {
        return String.format("ElectricCar{%s, %.1fkWh, range=%dkm}", super.toString(), batteryCapacityKWh, rangeKm);
    }
}

// 27
class PaymentCard {
    private String cardHolder;
    protected double balance;

    public PaymentCard(String cardHolder, double balance) {
        this.cardHolder = cardHolder;
        this.balance = balance;
    }

    public boolean pay(double amount) {
        if (amount <= 0.0 || balance < amount) return false;
        balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format("Card{holder='%s', bal=%.2f}", cardHolder, balance);
    }
}

class DebitCard extends PaymentCard {
    private double dailyLimit;

    public DebitCard(String cardHolder, double balance, double dailyLimit) {
        super(cardHolder, balance);
        this.dailyLimit = dailyLimit;
    }

    @Override
    public boolean pay(double amount) {
        if (amount > dailyLimit) return false;
        return super.pay(amount);
    }

    @Override
    public String toString() {
        return String.format("DebitCard{%s, limit=%.2f}", super.toString(), dailyLimit);
    }
}

class CashbackPlatinumCard extends DebitCard {
    private double cashbackPercent;
    private double accumulatedCashback;

    public CashbackPlatinumCard(String cardHolder, double balance, double dailyLimit, double cashbackPercent) {
        super(cardHolder, balance, dailyLimit);
        this.cashbackPercent = cashbackPercent;
    }

    @Override
    public boolean pay(double amount) {
        boolean ok = super.pay(amount);
        if (ok) {
            accumulatedCashback += amount * (cashbackPercent / 100.0);
        }
        return ok;
    }

    @Override
    public String toString() {
        return String.format("PlatinumCard{%s, cb=%.2f}", super.toString(), accumulatedCashback);
    }
}

// 28
class SecurityTerminal {
    public final String generateAuthHash(String user) {
        return "AUTH-SHA-" + (user == null ? "" : user.toUpperCase());
    }

    public String getWelcomeBanner() {
        return "Terminal Ready";
    }
}

class CustomTerminal extends SecurityTerminal {
    @Override
    public String getWelcomeBanner() {
        return "Custom Terminal Ready";
    }
    // Cannot override generateAuthHash because it is marked final in SecurityTerminal.
}

// 29
final class ImmutableServerCredentials {
    private final String host;
    private final int port;
    private final String apiKey;

    public ImmutableServerCredentials(String host, int port, String apiKey) {
        this.host = host;
        this.port = port;
        this.apiKey = apiKey;
    }

    public String getHost() {
        return host;
    }

    public int getPort() {
        return port;
    }

    @Override
    public String toString() {
        return String.format("Credentials{host='%s', port=%d, apiKey='***SECRET***'}", host, port);
    }
}

// 30
class Segment1D {
    protected double length;

    public Segment1D(double length) {
        this.length = Math.max(0.0, length);
    }

    @Override
    public String toString() {
        return String.format("Segment1D{len=%.2f}", length);
    }
}

class Square2D extends Segment1D {
    public Square2D(double side) {
        super(side);
    }

    public double getPerimeter() {
        return 4.0 * length;
    }

    public double getArea() {
        return length * length;
    }

    @Override
    public String toString() {
        return String.format("Square2D{%s, P=%.2f, S=%.2f}", super.toString(), getPerimeter(), getArea());
    }
}

class Cube3D extends Square2D {
    public Cube3D(double side) {
        super(side);
    }

    @Override
    public double getArea() {
        return 6.0 * super.getArea();
    }

    public double getVolume() {
        return length * length * length;
    }

    @Override
    public String toString() {
        return String.format("Cube3D{%s, surfS=%.2f, V=%.2f}", super.toString(), getArea(), getVolume());
    }
}

// 31
class User {
    private int id;
    private String email;

    public User(int id, String email) {
        this.id = id;
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format("User{id=%d, email='%s'}", id, email);
    }
}

class StudentUser extends User {
    private String groupCode;
    private double gpa;

    public StudentUser(int id, String email, String groupCode, double gpa) {
        super(id, email);
        this.groupCode = groupCode;
        this.gpa = gpa;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return String.format("StudentUser{%s, grp='%s', gpa=%.1f}", super.toString(), groupCode, gpa);
    }
}

class PostgraduateStudent extends StudentUser {
    private String thesisTopic;
    private String supervisorName;

    public PostgraduateStudent(int id, String email, String groupCode, double gpa, String thesisTopic, String supervisorName) {
        super(id, email, groupCode, gpa);
        this.thesisTopic = thesisTopic;
        this.supervisorName = supervisorName;
    }

    public boolean canDefendThesis() {
        return getGpa() >= 85.0 && thesisTopic != null && !thesisTopic.isBlank();
    }

    @Override
    public String toString() {
        return String.format("Postgrad{%s, thesis='%s', sup='%s'}", super.toString(), thesisTopic, supervisorName);
    }
}

// 32
class Medicine {
    private String name;
    private double price;
    private boolean isExpired;

    public Medicine(String name, double price, boolean isExpired) {
        this.name = name;
        this.price = price;
        this.isExpired = isExpired;
    }

    public boolean isExpired() {
        return isExpired;
    }

    @Override
    public String toString() {
        return String.format("Medicine{'%s', %.2f, exp=%s}", name, price, isExpired);
    }
}

class PrescriptionMedicine extends Medicine {
    private String doctorLicense;

    public PrescriptionMedicine(String name, double price, boolean isExpired, String doctorLicense) {
        super(name, price, isExpired);
        this.doctorLicense = doctorLicense;
    }

    public boolean canSell(boolean hasPrescription) {
        return !isExpired() && hasPrescription;
    }

    @Override
    public String toString() {
        return String.format("RxMed{%s, lic='%s'}", super.toString(), doctorLicense);
    }
}

class ControlledSubstance extends PrescriptionMedicine {
    private int patientAge;

    public ControlledSubstance(String name, double price, boolean isExpired, String doctorLicense, int patientAge) {
        super(name, price, isExpired, doctorLicense);
        this.patientAge = patientAge;
    }

    @Override
    public boolean canSell(boolean hasPrescription) {
        return super.canSell(hasPrescription) && patientAge >= 18;
    }

    @Override
    public String toString() {
        return String.format("Controlled{%s, age=%d}", super.toString(), patientAge);
    }
}

// 33
class Progression {
    protected double firstTerm;
    protected double step;

    public Progression(double firstTerm, double step) {
        this.firstTerm = firstTerm;
        this.step = step;
    }

    public double getTerm(int index) {
        return firstTerm;
    }

    public double[] generateFirstN(int n) {
        double[] res = new double[Math.max(0, n)];
        for (int i = 0; i < res.length; i++) {
            res[i] = getTerm(i + 1);
        }
        return res;
    }
}

class ArithmeticProgression extends Progression {
    public ArithmeticProgression(double firstTerm, double step) {
        super(firstTerm, step);
    }

    @Override
    public double getTerm(int n) {
        return firstTerm + (n - 1) * step;
    }

    @Override
    public String toString() {
        return String.format("AP(a1=%.1f, d=%.1f): %s", firstTerm, step, Arrays.toString(generateFirstN(5)));
    }
}

class GeometricProgression extends Progression {
    public GeometricProgression(double firstTerm, double step) {
        super(firstTerm, step);
    }

    @Override
    public double getTerm(int n) {
        return firstTerm * Math.pow(step, n - 1);
    }

    @Override
    public String toString() {
        return String.format("GP(b1=%.1f, q=%.1f): %s", firstTerm, step, Arrays.toString(generateFirstN(5)));
    }
}

// 34
class GradeSheet {
    private String studentName;
    protected int[] grades;

    public GradeSheet(String studentName, int[] grades) {
        this.studentName = studentName;
        this.grades = (grades == null) ? new int[0] : Arrays.copyOf(grades, grades.length);
    }

    public double calculateScore() {
        if (grades.length == 0) return 0.0;
        int sum = 0;
        for (int g : grades) sum += g;
        return (double) sum / grades.length;
    }

    @Override
    public String toString() {
        return String.format("GradeSheet{%s, avg=%.2f}", studentName, calculateScore());
    }
}

class WeightedGradeSheet extends GradeSheet {
    private double[] weights;

    public WeightedGradeSheet(String studentName, int[] grades, double[] weights) {
        super(studentName, grades);
        this.weights = (weights == null) ? new double[0] : Arrays.copyOf(weights, weights.length);
    }

    @Override
    public double calculateScore() {
        int len = Math.min(grades.length, weights.length);
        if (len == 0) return 0.0;
        double num = 0.0, den = 0.0;
        for (int i = 0; i < len; i++) {
            num += grades[i] * weights[i];
            den += weights[i];
        }
        return den != 0.0 ? num / den : 0.0;
    }

    @Override
    public String toString() {
        return String.format("Weighted{%s, weightedAvg=%.2f}", super.toString(), calculateScore());
    }
}

// 35
class LinearFunction {
    protected double k;
    protected double b;

    public LinearFunction(double k, double b) {
        this.k = k;
        this.b = b;
    }

    public double evaluate(double x) {
        return k * x + b;
    }

    @Override
    public String toString() {
        return "f(x) = " + k + "x + " + b;
    }
}

class QuadraticFunction extends LinearFunction {
    private double a;

    public QuadraticFunction(double a, double k, double b) {
        super(k, b);
        this.a = a;
    }

    @Override
    public double evaluate(double x) {
        return a * x * x + super.evaluate(x);
    }

    public double getVertexX() {
        return a != 0.0 ? -k / (2.0 * a) : 0.0;
    }

    @Override
    public String toString() {
        return a + "x^2 + " + super.toString().substring(7);
    }
}

// 36
class WarehouseItem {
    private String name;
    private int quantity;
    private double[] priceHistory;

    public WarehouseItem(String name, int quantity, double[] priceHistory) {
        this.name = name;
        this.quantity = quantity;
        this.priceHistory = (priceHistory == null) ? new double[0] : Arrays.copyOf(priceHistory, priceHistory.length);
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAveragePurchasePrice() {
        if (priceHistory.length == 0) return 0.0;
        double sum = 0.0;
        for (double p : priceHistory) sum += p;
        return sum / priceHistory.length;
    }

    @Override
    public String toString() {
        return String.format("Item{'%s', qty=%d, avgPrice=%.2f}", name, quantity, getAveragePurchasePrice());
    }
}

class DiscountedWarehouseItem extends WarehouseItem {
    private String markdownReason;
    private double discountPercent;

    public DiscountedWarehouseItem(String name, int quantity, double[] priceHistory, String markdownReason, double discountPercent) {
        super(name, quantity, priceHistory);
        this.markdownReason = markdownReason;
        this.discountPercent = discountPercent;
    }

    public double getSaleValueAtAvgCost() {
        return getQuantity() * getAveragePurchasePrice() * (1.0 - discountPercent / 100.0);
    }

    @Override
    public String toString() {
        return String.format("Discounted{%s, reason='%s', -%.1f%%}", super.toString(), markdownReason, discountPercent);
    }
}

// 37
class CinemaHall {
    private String hallName;
    protected boolean[][] seats;
    protected double baseTicketPrice;

    public CinemaHall(String hallName, int rows, int cols, double baseTicketPrice) {
        this.hallName = hallName;
        this.seats = new boolean[Math.max(1, rows)][Math.max(1, cols)];
        this.baseTicketPrice = baseTicketPrice;
    }

    public void bookSeat(int row, int col) {
        if (row >= 0 && row < seats.length && col >= 0 && col < seats[row].length) {
            seats[row][col] = true;
        }
    }

    public int getOccupiedCount() {
        int c = 0;
        for (boolean[] row : seats) for (boolean s : row) if (s) c++;
        return c;
    }

    public double calculateRevenue() {
        return getOccupiedCount() * baseTicketPrice;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(hallName + ":\n");
        for (boolean[] row : seats) {
            for (boolean s : row) sb.append(s ? "[X]" : "[O]");
            sb.append("\n");
        }
        return sb.toString().trim();
    }
}

class VipCinemaHall extends CinemaHall {
    private double complimentaryBarCost;

    public VipCinemaHall(String hallName, int rows, int cols, double baseTicketPrice, double complimentaryBarCost) {
        super(hallName, rows, cols, baseTicketPrice);
        this.complimentaryBarCost = complimentaryBarCost;
    }

    @Override
    public double calculateRevenue() {
        double rev = super.calculateRevenue();
        int lastRow = seats.length - 1;
        for (boolean s : seats[lastRow]) {
            if (s) rev += complimentaryBarCost;
        }
        return rev;
    }
}

// 38
class TeamLead extends Developer {
    private Developer[] teamMembers;
    private int memberCount;

    public TeamLead(String name, double salary, String programmingLanguage, int maxTeam) {
        super(name, salary, programmingLanguage);
        this.teamMembers = new Developer[Math.max(1, maxTeam)];
    }

    public void addTeamMember(Developer dev) {
        if (dev != null && memberCount < teamMembers.length) {
            teamMembers[memberCount++] = dev;
        }
    }

    public double getTotalTeamBudget() {
        double total = getSalary();
        for (int i = 0; i < memberCount; i++) {
            total += teamMembers[i].getSalary();
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("TeamLead{%s, members=%d, budget=%.2f}", super.toString(), memberCount, getTotalTeamBudget());
    }
}

// 39
class CharacterUnit {
    private String name;
    protected int hp;
    protected int maxHp;
    protected int armor;

    public CharacterUnit(String name, int maxHp, int armor) {
        this.name = name;
        this.maxHp = Math.max(1, maxHp);
        this.hp = this.maxHp;
        this.armor = Math.max(0, armor);
    }

    public void takeDamage(int rawDamage) {
        int actual = Math.max(1, rawDamage - armor);
        hp = Math.max(0, hp - actual);
    }

    private String hpBar() {
        int filled = (int) Math.round(10.0 * hp / maxHp);
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < 10; i++) sb.append(i < filled ? "█" : "░");
        return sb.append("]").toString();
    }

    @Override
    public String toString() {
        return String.format("%s %s %d/%d HP", name, hpBar(), hp, maxHp);
    }
}

class ShieldedPaladin extends CharacterUnit {
    private int shieldPoints;

    public ShieldedPaladin(String name, int maxHp, int armor, int shieldPoints) {
        super(name, maxHp, armor);
        this.shieldPoints = Math.max(0, shieldPoints);
    }

    @Override
    public void takeDamage(int rawDamage) {
        if (shieldPoints > 0) {
            if (rawDamage <= shieldPoints) {
                shieldPoints -= rawDamage;
                return;
            } else {
                int rem = rawDamage - shieldPoints;
                shieldPoints = 0;
                super.takeDamage(rem);
                return;
            }
        }
        super.takeDamage(rawDamage);
    }

    @Override
    public String toString() {
        return String.format("%s [Shield: %d]", super.toString(), shieldPoints);
    }
}
```[cite: 10]

### Запуск в консоли (из корня проекта)
```bash
javac -d out src/main/java/semester1/practice08/Practice08.java
java -cp out semester1.practice08.Practice08