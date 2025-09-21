interface Phone {
    void call();
}

interface Laptop {
    void compute();
}

class IPhone implements Phone {
    @Override
    public void call() {
        System.out.println("Calling from iPhone.");
    }
}

class GalaxyPhone implements Phone {
    @Override
    public void call() {
        System.out.println("Calling from Samsung Galaxy.");
    }
}

class MacBook implements Laptop {
    @Override   
    public void compute() {
        System.out.println("Computing on MacBook.");
    }
}

class GalaxyBook implements Laptop {
    @Override
    public void compute() {
        System.out.println("Computing on GalaxyBook.");
    }
}

interface PhoneFactory {
    Phone createPhone();
}

class IPhoneFactory implements PhoneFactory {
    @Override
    public Phone createPhone() {
        return new IPhone();
    }
}

class GalaxyPhoneFactory implements PhoneFactory {
    @Override
    public Phone createPhone() {
        return new GalaxyPhone();
    }
}

interface ElectronicsFactory {
    Phone createPhone();
    Laptop createLaptop();
}

class AppleFactory implements ElectronicsFactory {
    @Override
    public Phone createPhone() {
        return new IPhone();
    }

    @Override
    public Laptop createLaptop() {
        return new MacBook();
    }
}

class SamsungFactory implements ElectronicsFactory {
    @Override
    public Phone createPhone() {
        return new GalaxyPhone();
    }

    @Override
    public Laptop createLaptop() {
        return new GalaxyBook();
    }
}

public class ElectronicsDemo {
    public static void main(String[] args) {
        System.out.println("Factory Method Example:");
        PhoneFactory iphoneFactory = new IPhoneFactory();
        Phone iphone = iphoneFactory.createPhone();
        iphone.call();

        PhoneFactory galaxyFactory = new GalaxyPhoneFactory();
        Phone galaxyPhone = galaxyFactory.createPhone();
        galaxyPhone.call();

        System.out.println("\nAbstract Factory Example:");
        ElectronicsFactory appleFactory = new AppleFactory();
        Phone applePhone = appleFactory.createPhone();
        Laptop appleLaptop = appleFactory.createLaptop();
        applePhone.call();
        appleLaptop.compute();

        ElectronicsFactory samsungFactory = new SamsungFactory();
        Phone samsungPhone = samsungFactory.createPhone();
        Laptop samsungLaptop = samsungFactory.createLaptop();
        samsungPhone.call();
        samsungLaptop.compute();
    }
}
