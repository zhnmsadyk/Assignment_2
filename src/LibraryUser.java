class LibraryUser {
    private String name;

    public LibraryUser(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public void getAccessLevel() {
        System.out.println(name + " has Standard Access.");
    }
}

class PremiumUser extends LibraryUser {
    public PremiumUser(String name) {
        super(name);
    }

    @Override
    public void getAccessLevel() {
        System.out.println(getName() + " has Premium Access (can borrow more books).");
    }
}