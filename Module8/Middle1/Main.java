import java.util.ArrayList;
import java.util.List;

class Material {
    private String title;
    private boolean available;

    public Material(String title) {
        this.title = title;
        this.available = true;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available; }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}

class Book extends Material {
    public Book(String title) {
        super(title);
    }
}

    class Newspaper extends Material {
        public Newspaper(String title) {
            super(title);
        }
    }

    class Magazine extends Material {
        public Magazine(String title) {
            super(title);
        }
    }

    class ScientificWork extends Material {
        public ScientificWork(String title) {
            super(title);
        }
    }

    class Library {
        private List<Material> materials = new ArrayList<>();

        public void addMaterial(Material material) {
            materials.add(material);
            System.out.println("Материал " + material.getTitle() + " добавлен в библиотеку.");
        }

        public Material findMaterial(String title) {
            for (Material material : materials) {
                if (material.getTitle().equalsIgnoreCase(title)) {
                    return material;
                }
            }
            return null;

        }

        public void lendMaterial(String title) {
            Material material = findMaterial(title);
            if (material == null) {
                System.out.println("Такого материала нет в библиотеке.");
            } else if (!material.isAvailable()) {
                System.out.println("Материал уже выдан.");
            } else {

                material.setAvailable(false);

                System.out.println("Материал выдан читателю: " + material.getTitle());
            }
        }

        public void returnMaterial(String title) {
            Material material = findMaterial(title);
            if (material == null) {
                System.out.println("Такого материала нет в библиотеке.");
            } else if (material.isAvailable()) {
                System.out.println("Материал уже находится в библиотеке.");
            } else {
                material.setAvailable(true);
                System.out.println("Материал возвращён: " + material.getTitle());
            }
        }

        public void showMaterialCount() {
            System.out.println("Количество материалов: " + materials.size());
        }
    }

    public class Main {
        public static void main(String[] args) {
            Library library = new Library();

            library.addMaterial(new Book("Гордость и предубеждение"));
            library.addMaterial(new Book("Джейн Эйр"));
            library.addMaterial(new Book("Маленький принц"));
            library.addMaterial(new Book("Три мушкетёра"));
            library.addMaterial(new Book("Граф Монте-Кристо"));
            library.addMaterial(new Book("Великий Гэтсби"));
            library.addMaterial(new Book("Портрет Дориана Грея"));
            library.addMaterial(new Book("1984"));
            library.addMaterial(new Book("Унесённые ветром"));
            library.addMaterial(new Book("Остров сокровищ"));

            library.addMaterial(new Newspaper("The Times"));
            library.addMaterial(new Magazine("National Geographic"));
            library.addMaterial(new ScientificWork("Основы физики"));

            System.out.println("--------------------");
            library.showMaterialCount();

            System.out.println("--------------------");
            library.lendMaterial("Маленький принц");
            library.lendMaterial("Маленький принц");
            library.lendMaterial("Гарри Поттер");

            System.out.println("--------------------");
            library.returnMaterial("Маленький принц");

            System.out.println("--------------------");
            library.addMaterial(new Book("Гарри Поттер"));
            library.lendMaterial("Гарри Поттер");

            System.out.println("--------------------");
            library.showMaterialCount();
        }
    }

