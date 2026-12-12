module ru.vsu.cg.gladkikh.graphics {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.vsu.cg.gladkikh.graphics to javafx.fxml;
    exports ru.vsu.cg.gladkikh.graphics;
}