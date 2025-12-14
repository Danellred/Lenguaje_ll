package manager;

import dao.*;
import models.*;

import java.util.List;

public class Manager {

    // =============================
    // DAOS de TODAS las tablas
    // =============================
    private final ActorDAO actorDao;
    private final AddressDao addressDao;
    private final CategoryDao categoryDao;
    private final CityDao cityDao;
    private final CountryDao countryDao;
    private final CustomerDao customerDao;
    private final FilmDAO filmDao;
    private final FilmActorDao filmActorDao;
    private final FilmCategoryDao filmCategoryDao;
    private final FilmTextDao filmTextDao;
    private final InventoryDao inventoryDao;
    private final LanguageDao languageDao;
    private final PaymentDao paymentDao;
    private final RentalDao rentalDao;
    private final StaffDao staffDao;
    private final StoreDao storeDao;

    public Manager() {
    
        this.actorDao = new ActorDAO();
        this.addressDao = new AddressDao();
        this.categoryDao = new CategoryDao();
        this.cityDao = new CityDao();
        this.countryDao = new CountryDao();
        this.customerDao = new CustomerDao();
        this.filmDao = new FilmDAO();
        this.filmActorDao = new FilmActorDao();
        this.filmCategoryDao = new FilmCategoryDao();
        this.filmTextDao = new FilmTextDao();
        this.inventoryDao = new InventoryDao();
        this.languageDao = new LanguageDao();
        this.paymentDao = new PaymentDao();
        this.rentalDao = new RentalDao();
        this.staffDao = new StaffDao();
        this.storeDao = new StoreDao();
    }

    // =============================
    // COUNTRY
    // =============================
    public boolean addCountry(Country obj) { return countryDao.insert(obj); }
    public Country getCountry(int id) { return countryDao.getById(id);}
    public List<Country> getAllCountries() { return countryDao.getAll(); }
    public boolean updateCountry(Country obj) { return countryDao.update(obj); }
    public boolean deleteCountry(int id) { return countryDao.delete(id); }

    // =============================
    // CITY
    // =============================
    public boolean addCity(City obj) { return cityDao.insert(obj); }
    public City getCity(int id) { return cityDao.getById(id); }
    public List<City> getAllCities() { return cityDao.getAll(); }
    public boolean updateCity(City obj) { return cityDao.update(obj); }
    public boolean deleteCity(int id) { return cityDao.delete(id); }

    // =============================
    // ADDRESS
    // =============================
    public boolean addAddress(Address obj) { return addressDao.insert(obj); }
    public Address getAddress(int id) { return addressDao.getById(id); }
    public List<Address> getAllAddress() { return addressDao.getAll(); }
    public boolean updateAddress(Address obj) { return addressDao.update(obj); }
    public boolean deleteAddress(int id) { return addressDao.delete(id); }

    // =============================
    // STAFF
    // =============================
    public boolean addStaff(Staff obj) { return staffDao.insert(obj); }
    public Staff getStaff(int id) { return staffDao.getById(id); }
    public List<Staff> getAllStaff() { return staffDao.getAll(); }
    public boolean updateStaff(Staff obj) { return staffDao.update(obj); }
    public boolean deleteStaff(int id) { return staffDao.delete(id); }

    // =============================
    // STORE
    // =============================
    public boolean addStore(Store obj) { return storeDao.insert(obj); }
    public Store getStore(int id) { return storeDao.getById(id); }
    public List<Store> getAllStores() { return storeDao.getAll(); }
    public boolean updateStore(Store obj) { return storeDao.update(obj); }
    public boolean deleteStore(int id) { return storeDao.delete(id); }

    // =============================
    // ACTOR
    // =============================
    public boolean addActor(Actor obj) { return actorDao.insert(obj); }
    public Actor getActor(int id) { return actorDao.getById(id); }
    public List<Actor> getAllActors() { return actorDao.getAll(); }
    public boolean updateActor(Actor obj) { return actorDao.update(obj); }
    public boolean deleteActor(int id) { return actorDao.delete(id); }

    public boolean addCategory(Category obj) { return categoryDao.insert(obj); }
    public Category getCategory(int id) { return categoryDao.getById(id); }
    public List<Category> getAllCategories() { return categoryDao.getAll(); }
    public boolean updateCategory(Category obj) { return categoryDao.update(obj); }
    public boolean deleteCategory(int id) { return categoryDao.delete(id); }

    public boolean addFilm(Film obj) { return filmDao.insert(obj); }
    //ppp
    public Film getFilmById(int id) { return filmDao.getById(id); }
    public List<Film> getAllFilms() { return filmDao.getAll(); }
    public boolean updateFilm(Film obj) { return filmDao.update(obj); }
    public boolean deleteFilm(int id) { return filmDao.delete(id); }

    public boolean addFilmActor(FilmActor obj) { return filmActorDao.insert(obj); }

    public FilmActor getFilmActor(int  actorId, int filmId) { return filmActorDao.getByIds(actorId, filmId); }
    public List<FilmActor> getAllFilmActors() { return filmActorDao.getAll(); }

    public boolean updateFilmActor(FilmActor obj) { return filmActorDao.update(obj); }

    public boolean deleteFilmActor(int actorId, int filmId) { return filmActorDao.delete(actorId, filmId); }

    public boolean addFilmCategory(FilmCategory obj) { return filmCategoryDao.insert(obj); }

    public FilmCategory getFilmCategory(int filmId, int categoryId) { return filmCategoryDao.getByIds(filmId, categoryId); }
    public List<FilmCategory> getAllFilmCategories() { return filmCategoryDao.getAll(); }

    public boolean updateFilmCategory(FilmCategory obj) { return filmCategoryDao.update(obj); }
    public boolean deleteFilmCategory(int filmId, int categoryId) { return filmCategoryDao.delete(filmId, categoryId); }

    public List<FilmText> getAllFilmText() { return filmTextDao.getAll(); }

    public boolean addInventory(Inventory obj) { return inventoryDao.insert(obj); }
    public Inventory getInventory(int id) { return inventoryDao.getById(id); }
    public List<Inventory> getAllInventory() { return inventoryDao.getAll(); }
    public boolean updateInventory(Inventory obj) { return inventoryDao.update(obj); }
    public boolean deleteInventory(int id) { return inventoryDao.delete(id); }

    public boolean addLanguage(Language obj) { return languageDao.insert(obj); }
    public Language getLanguage(int id) { return languageDao.getById(id); }
    public List<Language> getAllLanguages() { return languageDao.getAll(); }
    public boolean updateLanguage(Language obj) { return languageDao.update(obj); }
    public boolean deleteLanguage(int id) { return languageDao.delete(id); }

    public boolean addPayment(Payment obj) { return paymentDao.insert(obj); }
    public Payment getPayment(int id) { return paymentDao.getById(id); }
    public List<Payment> getAllPayments() { return paymentDao.getAll(); }
    public boolean updatePayment(Payment obj) { return paymentDao.update(obj); }
    public boolean deletePayment(int id) { return paymentDao.delete(id); }

    public boolean addRental(Rental obj) { return rentalDao.post(obj); }
    public Rental getRental(int id) { return rentalDao.get(id); }
    public List<Rental> getAllRentals() { return rentalDao.getAll(); }
    public boolean updateRental(Rental obj) { return rentalDao.put(obj); }
    public boolean deleteRental(int id) { return rentalDao.delete(id); }

}
