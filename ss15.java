package ss15;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ss15 {
    public static MovieManager<Movie> movieManager = new MovieManager<>();
    public static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    public static class Movie {
        private int id;
        private String title;
        private String director;
        private LocalDate releaseDate;
        private float rating;

        public Movie() {
        }

        public Movie(int id, String title, String director, LocalDate releaseDate, float rating) {
            this.id = id;
            this.title = title;
            this.director = director;
            this.releaseDate = releaseDate;
            this.rating = rating;
        }

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDirector() {
            return director;
        }

        public void setDirector(String director) {
            this.director = director;
        }

        public LocalDate getReleaseDate() {
            return releaseDate;
        }

        public void setReleaseDate(LocalDate releaseDate) {
            this.releaseDate = releaseDate;
        }

        public float getRating() {
            return rating;
        }

        public void setRating(float rating) {
            this.rating = rating;
        }

    }

    public static class MovieManager<T> {
        private List<T> list = new ArrayList<>();

        public void addMovie(T item) {
            list.add(item);
        }

        public void searchMovieByName(String name) {
            for (T item : list) {
                if (item instanceof Movie && ((Movie) item).getTitle().equalsIgnoreCase(name)) {
                    System.out.println(item);
                }
            }
        }

        public void fillMovieByRate(float rate) {
            for (T item : list) {
                if (item instanceof Movie && ((Movie) item).getRating() >= rate) {
                    System.out.println(item);
                }

            }
        }

        public void displayAll() {
            if (list.isEmpty()) {
                System.out.println("Danh sách trống.");
            } else {
                for (T item : list) {
                    System.out.println(item);
                }
            }
        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Chọn chức năng: ");
            System.out.println("1. Thêm phim");
            System.out.println("2. Xóa phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Hiển thị phim");
            System.out.println("5. Tìm kiếm phim theo tên");
            System.out.println("6. Lọc phim theo rating");
            System.out.println("7. Thoát");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    inputMovie(sc);
                    break;
                case 2:
                    removeMovie(sc);
                    break;
                case 3:
                    updateMovie(sc);
                    break;
                case 4:
                    movieManager.displayAll();
                    break;
                case 5:
                    System.out.println("Nhập tên phim: ");
                    movieManager.searchMovieByName(sc.nextLine());
                    break;
                case 6:
                    System.out.println("Nhập rating tối thiểu: ");
                    movieManager.fillMovieByRate(Float.parseFloat(sc.nextLine()));
                    break;
                case 7:
                    System.exit(0);
                default:
                    break;
            }
        }
    }
    public static void inputMovie(Scanner sc) {
        System.out.println("Nhập ID phim: ");
        int id = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập tiêu đề phim: ");
        String title = sc.nextLine();
        System.out.println("Nhập đạo diễn: ");
        String director = sc.nextLine();
        System.out.println("Nhập ngày phát hành (dd-mm-yyyy): ");
        LocalDate releaseDate = LocalDate.parse(sc.nextLine(), formatter);
        System.out.println("Nhập rating: ");
        float rating = Float.parseFloat(sc.nextLine());
        movieManager.addMovie(new Movie(id, title, director, releaseDate, rating));
        System.out.println("Thêm phim thành công");
    }

    public static void removeMovie(Scanner sc) {
        System.out.println("Nhập id phim cần xóa: ");
        int id = Integer.parseInt(sc.nextLine());
        for (Movie item : movieManager.list) {
            if (item.getId() == id) {
                movieManager.list.remove(item);
                System.out.println("Phim đã được xóa thành công");
            } else {
                System.out.println("Không tìm thấy");
            }
        }
    }
    public static void updateMovie(Scanner sc) {
        System.out.println("Nhập id phim muốn sửa: ");
        int id = Integer.parseInt(sc.nextLine());
        Movie mv = null;
        for (Movie item : movieManager.list) {
            if (item.getId() == id) {
                mv = item;
                break;
            }
        }

        if (mv != null) {
            System.out.println("Nhập thông tin mới");
            System.out.println("Tiêu đề: ");
            String title = sc.nextLine();
            if(!title.isEmpty()){
                mv.setTitle(title);
            }

            System.out.print("Đạo diễn mới: ");
            String director = sc.nextLine();
            if (!director.isEmpty()) mv.setDirector(director);

            System.out.print("Rating mới: ");
            String rateStr = sc.nextLine();
            if (!rateStr.isEmpty()) mv.setRating(Float.parseFloat(rateStr));

            System.out.println("Cập nhật thành công!");
        }else {
            System.out.println("Không tìm thấy ID!");
        }
    }
}
