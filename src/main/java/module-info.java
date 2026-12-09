module ru.vsu.cg.gladkikh.rasterizationfxapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.vsu.cg.gladkikh.rasterizationfxapp to javafx.fxml;
    exports ru.vsu.cg.gladkikh.rasterizationfxapp;
}