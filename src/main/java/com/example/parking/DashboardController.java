package com.example.parking;

import com.example.parking.dao.AdminDAO;
import com.example.parking.dao.CustomerDAO;
import com.example.parking.dao.ParkingSessionDAO;
import com.example.parking.dao.PaymentDAO;
import com.example.parking.model.Customer;
import com.example.parking.model.HistoryEntry;
import com.example.parking.model.ParkingSession;
import com.example.parking.model.RevenueDetail;
import com.example.parking.service.CustomerService;
import com.example.parking.service.ParkingSessionService;
import com.example.parking.service.ParkingSpotService;
import com.example.parking.service.PaymentService;
import javafx.animation.ScaleTransition;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.sql.Timestamp;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

public class DashboardController implements Initializable {

    private  String name;
    public void setName(String name) {
        this.name = name;
        if (username != null) {
            username.setText(name);
        }
    }

    @FXML
    private Button close;

    @FXML
    private AnchorPane customer_form;

    @FXML
    private TextField customer_search;

    @FXML
    private TableView<HistoryEntry> customer_table;

    @FXML
    private TableColumn<HistoryEntry, String> customer_name;

    @FXML
    private TableColumn<HistoryEntry, String> customer_plate;

    @FXML
    private TableColumn<HistoryEntry, String> customer_type;

    @FXML
    private TableColumn<HistoryEntry, String> customer_session;

    @FXML
    private TableColumn<HistoryEntry, String> customer_spot;

    @FXML
    private TableColumn<HistoryEntry, String> customer_subs;

    @FXML
    private TableColumn<HistoryEntry, String> customer_entry;

    @FXML
    private TableColumn<HistoryEntry, String> customer_exit;

    @FXML
    private Label dashboard_spot3;

    @FXML
    private Label dashboard_spot2;

    @FXML
    private Button dashboard_btn;

    @FXML
    private Button dashboard_car;

    @FXML
    private AreaChart<String, Number> dashboard_chart;

    @FXML
    private PieChart money_pie;

    @FXML
    private StackedBarChart<String, Number> money_bar;

    @FXML
    private CategoryAxis xAxis;

    @FXML
    private NumberAxis yAxis;

    @FXML
    private Label dashboard_customers;

    @FXML
    private AnchorPane dashboard_form;

    @FXML
    private Button dashboard_history;

    @FXML
    private Button dashboard_money;

    @FXML
    private Label dashboard_spot1;

    @FXML
    private Button dashboard_ticket;

    @FXML
    private Button dashboard_vip;

    @FXML
    private Button logout;

    @FXML
    private AnchorPane main_form;

    @FXML
    private Button minimize;

    @FXML
    private AnchorPane money_form;

    @FXML
    private Label money_total;

    @FXML
    private Label money_daily;

    @FXML
    private Label money_vip;

    @FXML
    private Label money_growth;

    @FXML
    private Label money_change_total;

    @FXML
    private Label money_change_vip;

    @FXML
    private TableView<RevenueDetail> money_table;

    @FXML
    private Button money_day;

    @FXML
    private Button money_type;

    @FXML
    private TableColumn<RevenueDetail, String> money_col_date;

    @FXML
    private TableColumn<RevenueDetail, String> money_col_total;

    @FXML
    private TableColumn<RevenueDetail, String> money_col_standard;

    @FXML
    private TableColumn<RevenueDetail, String> money_col_vip;

    @FXML
    private TableColumn<RevenueDetail, String> money_col_occupancy;

    @FXML
    private TableColumn<RevenueDetail, String> money_col_performance;

    @FXML
    private Label money_change_growth;

    @FXML
    private AnchorPane parkingTicket_form;

    @FXML
    private TextField parkingTicket_name;

    @FXML
    private Button parkingTicket_reset;

    @FXML
    private Label parkingTicket_sci_duration;

    @FXML
    private Label parkingTicket_sci_entry;

    @FXML
    private Label parkingTicket_sci_exit;

    @FXML
    private Label parkingTicket_sci_name;

    @FXML
    private Button parkingTicket_sci_pay;

    @FXML
    private Label parkingTicket_sci_plate;

    @FXML
    private Button parkingTicket_sci_receipt;

    @FXML
    private Label parkingTicket_sci_spot;

    @FXML
    private Label parkingTicket_sci_subs;

    @FXML
    private Label parkingTicket_sci_total;

    @FXML
    private Label parkingTicket_sci_type;

    @FXML
    private Button parkingTicket_select;

    @FXML
    private ComboBox<String> parkingTicket_subs;

    @FXML
    private ComboBox<String> parkingTicket_plate;

    @FXML
    private Button parking_add;

    @FXML
    private TableView<Customer> parking_table;

    @FXML
    private TableColumn<Customer, String> parking_col_expiring;


    @FXML
    private TableColumn<Customer, String> parking_col_entry;

    @FXML
    private TableColumn<Customer, String> parking_col_tel;

    @FXML
    private TableColumn<Customer, String> parking_col_subs;

    @FXML
    private TableColumn<Customer, String> parking_col_plate;

    @FXML
    private TableColumn<Customer, String> parking_col_name;

    @FXML
    private TableColumn<Customer, String> parking_col_type;

    @FXML
    private Button parking_delete;

    @FXML
    private DatePicker parking_entry;

    @FXML
    private AnchorPane parking_form;

    @FXML
    private TextField parking_name;

    @FXML
    private TextField parking_plate;

    @FXML
    private Button parking_reset;

    @FXML
    private TextField parking_search;

    @FXML
    private ComboBox<Customer.SubscriptionType> parking_subs;

    @FXML
    private TextField parking_tel;

    @FXML
    private ComboBox<Customer.VehicleType> parking_type;

    @FXML
    private Button parking_update;

    @FXML
    private Label username;

    @FXML
    private AnchorPane vip_form;

    @FXML
    private TableColumn<Customer, String> vip_col_expiring;

    @FXML
    private TableColumn<Customer, String> vip_customer;

    @FXML
    private Label vip_expiring;

    @FXML
    private TableColumn<Customer, String> vip_plate;

    @FXML
    private Label vip_renewal;

    @FXML
    private Label vip_revenue;

    @FXML
    private TextField vip_search;

    @FXML
    private TableColumn<Customer, String> vip_status;

    @FXML
    private TableColumn<Customer, String> vip_subs;

    @FXML
    private Label vip_total;

    @FXML
    private Label vip_change_total;

    @FXML
    private Label vip_change_revenue;

    @FXML
    private Label vip_change_expiring;

    @FXML
    private Label vip_change_renewal;

    @FXML
    private TableView<Customer> vip_table;

    //variables
    private double x=0;
    private double y=0;
    private final CustomerService customerService = new CustomerService();
    private final ParkingSpotService parkingSpotService = new ParkingSpotService();
    private final ParkingSessionService parkingSessionService = new ParkingSessionService();
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final PaymentService paymentService = new PaymentService();
    private final PaymentDAO paymentDAO = new PaymentDAO();
    private final ParkingSessionDAO parkingSessionDAO = new ParkingSessionDAO();
    private final AdminDAO adminDAO = new AdminDAO();

    public void close(ActionEvent e){
        System.exit(0);
    }

    public void minimize(ActionEvent e){
        Stage stage = (Stage)main_form.getScene().getWindow();
        stage.setIconified(true);
    }

    public void switchForm(ActionEvent e){
        if(e.getSource() == dashboard_btn){
            dashboard_form.setVisible(true);
            parking_form.setVisible(false);
            parkingTicket_form.setVisible(false);
            customer_form.setVisible(false);
            vip_form.setVisible(false);
            money_form.setVisible(false);

            dashboard_btn.setStyle("-fx-background-color: linear-gradient(to right, #36d1dc, #5b86e5);");
            dashboard_car.setStyle("-fx-background-color: transparent");
            dashboard_ticket.setStyle("-fx-background-color: transparent");
            dashboard_history.setStyle("-fx-background-color: transparent");
            dashboard_vip.setStyle("-fx-background-color: transparent");
            dashboard_money.setStyle("-fx-background-color: transparent");
        } else if (e.getSource() == dashboard_car) {
            dashboard_form.setVisible(false);
            parking_form.setVisible(true);
            parkingTicket_form.setVisible(false);
            customer_form.setVisible(false);
            vip_form.setVisible(false);
            money_form.setVisible(false);

            dashboard_car.setStyle("-fx-background-color: linear-gradient(to right, #36d1dc, #5b86e5);");
            dashboard_btn.setStyle("-fx-background-color: transparent");
            dashboard_ticket.setStyle("-fx-background-color: transparent");
            dashboard_history.setStyle("-fx-background-color: transparent");
            dashboard_vip.setStyle("-fx-background-color: transparent");
            dashboard_money.setStyle("-fx-background-color: transparent");
        } else if (e.getSource() == dashboard_ticket) {
            dashboard_form.setVisible(false);
            parking_form.setVisible(false);
            parkingTicket_form.setVisible(true);
            customer_form.setVisible(false);
            vip_form.setVisible(false);
            money_form.setVisible(false);

            dashboard_ticket.setStyle("-fx-background-color: linear-gradient(to right, #36d1dc, #5b86e5);");
            dashboard_car.setStyle("-fx-background-color: transparent");
            dashboard_btn.setStyle("-fx-background-color: transparent");
            dashboard_history.setStyle("-fx-background-color: transparent");
            dashboard_vip.setStyle("-fx-background-color: transparent");
            dashboard_money.setStyle("-fx-background-color: transparent");
        } else if (e.getSource() == dashboard_history) {
            dashboard_form.setVisible(false);
            parking_form.setVisible(false);
            parkingTicket_form.setVisible(false);
            customer_form.setVisible(true);
            vip_form.setVisible(false);
            money_form.setVisible(false);

            dashboard_history.setStyle("-fx-background-color: linear-gradient(to right, #36d1dc, #5b86e5);");
            dashboard_car.setStyle("-fx-background-color: transparent");
            dashboard_ticket.setStyle("-fx-background-color: transparent");
            dashboard_btn.setStyle("-fx-background-color: transparent");
            dashboard_vip.setStyle("-fx-background-color: transparent");
            dashboard_money.setStyle("-fx-background-color: transparent");
        } else if (e.getSource() == dashboard_vip) {
            dashboard_form.setVisible(false);
            parking_form.setVisible(false);
            parkingTicket_form.setVisible(false);
            customer_form.setVisible(false);
            vip_form.setVisible(true);
            money_form.setVisible(false);

            dashboard_vip.setStyle("-fx-background-color: linear-gradient(to right, #36d1dc, #5b86e5);");
            dashboard_car.setStyle("-fx-background-color: transparent");
            dashboard_ticket.setStyle("-fx-background-color: transparent");
            dashboard_history.setStyle("-fx-background-color: transparent");
            dashboard_btn.setStyle("-fx-background-color: transparent");
            dashboard_money.setStyle("-fx-background-color: transparent");
        } else if (e.getSource() == dashboard_money) {
            dashboard_form.setVisible(false);
            parking_form.setVisible(false);
            parkingTicket_form.setVisible(false);
            customer_form.setVisible(false);
            vip_form.setVisible(false);
            money_form.setVisible(true);

            dashboard_money.setStyle("-fx-background-color: linear-gradient(to right, #36d1dc, #5b86e5);");
            dashboard_car.setStyle("-fx-background-color: transparent");
            dashboard_ticket.setStyle("-fx-background-color: transparent");
            dashboard_history.setStyle("-fx-background-color: transparent");
            dashboard_vip.setStyle("-fx-background-color: transparent");
            dashboard_btn.setStyle("-fx-background-color: transparent");
        }
    }

    public void defaultBtn(){
        dashboard_btn.setStyle("-fx-background-color: linear-gradient(to right, #36d1dc, #5b86e5);");
        dashboard_car.setStyle("-fx-background-color: transparent");
        dashboard_ticket.setStyle("-fx-background-color: transparent");
        dashboard_history.setStyle("-fx-background-color: transparent");
        dashboard_vip.setStyle("-fx-background-color: transparent");
        dashboard_money.setStyle("-fx-background-color: transparent");
    }

    public void logout(){
        try {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation Message");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to logout ?");

            Optional<ButtonType> optionalButtonType = alert.showAndWait();

            if(optionalButtonType.get().equals(ButtonType.OK)){
                logout.getScene().getWindow().hide();

                Parent root = FXMLLoader.load(getClass().getResource("LoginScreen.fxml"));
                Stage stage = new Stage();
                Scene scene = new Scene(root);

                root.setOnMousePressed((MouseEvent event) -> {
                    x = event.getSceneX();
                    y = event.getSceneY();
                });
                root.setOnMouseDragged((MouseEvent event) -> {
                    stage.setX(event.getSceneX() - x);
                    stage.setY(event.getSceneY() - y);
                    stage.setOpacity(.8);
                });
                root.setOnMouseReleased((MouseEvent event) -> {
                    stage.setOpacity(1);
                });

                stage.initStyle(StageStyle.TRANSPARENT);

                stage.setScene(scene);
                stage.show();
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void showAlert(Alert.AlertType type, String title, String message){
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    //dashboard
    private void initializeDashboard() {
        dashboard_customers.setText(String.valueOf(customerService.getTotalCustomers()));
        updateSpots();
    }
    public void updateSpots(){
        dashboard_spot1.setText(String.valueOf(parkingSpotService.getAvilableSpotsByType(Customer.VehicleType.FOUR_WHEELER)));
        dashboard_spot2.setText(String.valueOf(parkingSpotService.getAvilableSpotsByType(Customer.VehicleType.TWO_WHEELER)));
        dashboard_spot3.setText(String.valueOf(parkingSpotService.getAvilableSpotsByType(Customer.VehicleType.TRUCK)));
    }
    public void loadIncomeChart() {
        dashboard_chart.getData().clear(); // Clear old data first

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Daily Income");

        Map<String, Double> incomeData = paymentService.getDailyIncome();

        if (incomeData.isEmpty()) {
            System.out.println("No income data available!");
            return;
        }

        for (Map.Entry<String, Double> entry : incomeData.entrySet()) {
            XYChart.Data<String, Number> data = new XYChart.Data<>(entry.getKey(), entry.getValue());
            series.getData().add(data);

            // Animate: scale each data point when added
            data.nodeProperty().addListener((obs, oldNode, newNode) -> {
                if (newNode != null) {
                    newNode.setStyle("-fx-background-color: #4CAF50, white; -fx-background-insets: 0, 2;");
                    newNode.setScaleX(0);
                    newNode.setScaleY(0);

                    ScaleTransition st = new ScaleTransition(Duration.millis(500), newNode);
                    st.setToX(1);
                    st.setToY(1);
                    st.play();
                }
            });
        }

        dashboard_chart.getData().add(series);

        Platform.runLater(this::styleChart);
    }
    private void styleChart() {
        dashboard_chart.setCreateSymbols(true);
        dashboard_chart.setLegendVisible(false);
        dashboard_chart.setHorizontalGridLinesVisible(false);
        dashboard_chart.setVerticalGridLinesVisible(false);
        dashboard_chart.setAnimated(true);

        Node seriesLine = dashboard_chart.lookup(".chart-series-line");
        if (seriesLine != null) {
            seriesLine.setStyle("-fx-stroke: #2196F3; -fx-stroke-width: 2px;");
        }

        Node plotBackground = dashboard_chart.lookup(".chart-plot-background");
        if (plotBackground != null) {
            plotBackground.setStyle("-fx-background-color: transparent;");
        }

        Node legend = dashboard_chart.lookup(".chart-legend");
        if (legend != null) {
            legend.setStyle("-fx-background-color: transparent;");
        }
    }



    //parking
    public void handleAdd(){
        String name = parking_name.getText();
        String plate = parking_plate.getText();
        String phone = parking_tel.getText();
        String type = parking_type.getValue().toString(); // e.g. "2-WHEELER"
        String subscription = parking_subs.getValue().toString(); // WEEKLY, etc.
        LocalDate selectedDate = parking_entry.getValue();
        LocalDateTime entryTime = LocalDateTime.of(selectedDate, LocalTime.now());

        if(customerDAO.isPlateExists(parking_plate.getText())){
            showAlert(Alert.AlertType.ERROR, "ERROR", "A customer with this number plate already exists.");
        }
        else{
            Customer customer = new Customer(name, type, plate, phone, subscription, entryTime);
            boolean success = parkingSessionService.checkInNewCustomer(customer, entryTime);
            if (success){
                showAlert(Alert.AlertType.INFORMATION, "Success", "Customer successfully checked in!");
                clearForm();
                refreshTable();
                refreshTable1();
                initializeDashboard();
                loadVIPStatistics();
                refreshVIPTable();
                loadRevenueStatistics();
                loadRevenuePieChart();
                loadRevenueStackedBarChart();
                loadRevenueByDay();
            }
            else {
                showAlert(Alert.AlertType.ERROR, "Error", "Failed to add customer!");
            }
        }
    }

    public void refreshTable(){
        List<Customer> customers = customerDAO.getAllCustomers();
        ObservableList<Customer> observableList = FXCollections.observableArrayList(customers);
        parking_table.setItems(observableList);
    }

    private void clearForm() {
        parking_name.clear();
        parking_plate.clear();
        parking_tel.clear();
        parking_type.setValue(null);
        parking_subs.setValue(null);
        parking_entry.setValue(null);
    }

    public void handleUpdate() {
        Customer selected = parking_table.getSelectionModel().getSelectedItem(); // You forgot to retrieve the original selected row
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "No customer selected to update.");
            return;
        }
        LocalDate selectedDate = parking_entry.getValue();
        LocalDateTime entryTime = LocalDateTime.of(selectedDate, LocalTime.now());
        Customer updated = new Customer(
                parking_name.getText(),
                parking_type.getValue().toString(),
                parking_plate.getText(),
                parking_tel.getText(),
                parking_subs.getValue().toString(),
                entryTime
        );
        // Check if number plate already used by someone else
        if (customerDAO.isPlateUsedByAnother(updated.getNumberPlate(), selected.getCustomerId())) {
            showAlert(Alert.AlertType.ERROR, "Duplicate Plate", "This number plate is already used by another customer.");
            return;
        }
        // Proceed with update
        updated.setCustomerId(selected.getCustomerId());
        boolean isUpdated = customerService.updateCustomer(updated, selected.getNumberPlate());
        if (isUpdated) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "Customer updated successfully!");
            refreshTable();
            refreshTable1();
            clearForm();
            initializeDashboard();
            loadVIPStatistics();
            refreshVIPTable();
            loadRevenueStatistics();
            loadRevenuePieChart();
            loadRevenueStackedBarChart();
            loadRevenueByDay();
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Could not update customer. Please try again.");
        }
    }

    public void handleReset(){
        clearForm();
    }

    public void handleDelete(){
        Customer selected = parking_table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "No customer selected to delete.");
            return;
        }
        boolean isDeleted = customerService.deleteCustomer(selected.getNumberPlate());
        if (isDeleted) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "Customer deleted successfully!");
            refreshTable();
            refreshTable1();
            clearForm();
            initializeDashboard();
            loadVIPStatistics();
            refreshVIPTable();
            loadRevenueStatistics();
            loadRevenuePieChart();
            loadRevenueStackedBarChart();
            loadRevenueByDay();
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Could not delete customer. Maybe they have a session?");
        }
    }

    public ObservableList<Customer> masterData;
    public void refreshTable1() {
        List<Customer> customers = customerDAO.getAllCustomers();
        masterData = FXCollections.observableArrayList(customers);

        FilteredList<Customer> filteredList = new FilteredList<>(masterData, c -> true);

        parking_search.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(customer -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();

                return customer.getName().toLowerCase().contains(lowerCaseFilter) ||
                        customer.getNumberPlate().toLowerCase().contains(lowerCaseFilter) ||
                        customer.getPhoneNumber().toLowerCase().contains(lowerCaseFilter);
            });
        });

        SortedList<Customer> sortedList = new SortedList<>(filteredList);
        sortedList.comparatorProperty().bind(parking_table.comparatorProperty());

        parking_table.setItems(sortedList);
    }

    //vip
    public void loadVIPStatistics(){
        int totalVIPs = customerService.getTotalVIPCustomers();
        int currentMonthVIPs = customerService.getVIPCustomersByMonth(LocalDateTime.now().getYear(), LocalDateTime.now().getMonthValue());
        int lastMonthVIPs = customerService.getVIPCustomersByMonth(LocalDateTime.now().getYear(), LocalDateTime.now().minusMonths(1).getMonthValue());
        double thisMonthRevenue = customerService.getMonthlyRevenue(LocalDateTime.now().getYear(), LocalDateTime.now().getMonthValue());
        double lastMonthRevenue = customerService.getMonthlyRevenue(LocalDateTime.now().getYear(), LocalDateTime.now().minusMonths(1).getMonthValue());
        int expiringSoon = customerService.getExpiringSoonCustomers(7);
        int renewalRate = (totalVIPs - expiringSoon); //customers that didn't expire soon are considered renewed
        //set the values to label
        vip_total.setText(String.valueOf(totalVIPs));
        vip_revenue.setText(String.valueOf(currentMonthVIPs));
        vip_expiring.setText(String.valueOf(thisMonthRevenue));
        vip_renewal.setText(String.valueOf(renewalRate));
        //calculate the % change
        updatePercentage(vip_change_total,currentMonthVIPs,lastMonthVIPs);
        updatePercentage(vip_change_revenue, thisMonthRevenue, lastMonthRevenue);
        updatePercentage(vip_change_expiring, expiringSoon, totalVIPs); //percentage of total
        updatePercentage(vip_change_renewal, renewalRate, totalVIPs);   //percentage of total
    }

    public void updatePercentage(Label label, double current, double previous){
        if (previous == 0) {
            label.setText("+100%");
            label.setStyle("-fx-text-fill: green;");
        } else {
            double growth = ((current - previous) / previous) * 100;
            String formattedGrowth = String.format("%.1f", growth);

            if (growth >= 0) {
                label.setText("↑ " + formattedGrowth + "%");
                label.setStyle("-fx-text-fill: green;");
            } else {
                label.setText("↓ " + formattedGrowth.replace("-", "") + "%");
                label.setStyle("-fx-text-fill: red;");
            }
        }
    }

    public ObservableList<Customer> vipMasterData;
    public void refreshVIPTable() {
        List<Customer> vipCustomers = customerDAO.getAllCustomers().stream()
                .filter(c -> c.getHasSubscription() != Customer.SubscriptionType.NONE)
                .collect(Collectors.toList());

        for (Customer customer : vipCustomers) {
            LocalDateTime expiry = parkingSessionDAO.getLatestSubscriptionExpiry(customer.getCustomerId());
            customer.setExpiringDate(customer.getCustomerId(), expiry);
        }

        vipMasterData = FXCollections.observableArrayList(vipCustomers);

        FilteredList<Customer> filteredList = new FilteredList<>(vipMasterData, c -> true);
        vip_search.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(customer -> {
                if (newValue == null || newValue.isEmpty()) return true;
                String lowerCaseFilter = newValue.toLowerCase();
                return customer.getName().toLowerCase().contains(lowerCaseFilter)
                        || customer.getNumberPlate().toLowerCase().contains(lowerCaseFilter)
                        || customer.getHasSubscription().name().toLowerCase().contains(lowerCaseFilter);
            });
        });

        SortedList<Customer> sortedList = new SortedList<>(filteredList);
        sortedList.comparatorProperty().bind(vip_table.comparatorProperty());
        vip_col_expiring.setCellValueFactory(c -> {
            LocalDateTime date = c.getValue().getExpiringDate(c.getValue().getCustomerId());
            return new SimpleStringProperty(date != null ? date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) : "");
        });
        vip_table.setItems(sortedList);
    }
    
    //exit & pay
    public void clearExitAndPayForm(){
        parkingTicket_name.clear();
        parkingTicket_plate.setValue(null);
        parkingTicket_subs.setValue(null);
        parkingTicket_sci_name.setText("label");
        parkingTicket_sci_plate.setText("label");
        parkingTicket_sci_type.setText("label");
        parkingTicket_sci_subs.setText("label");
        parkingTicket_sci_spot.setText("label");
        parkingTicket_sci_entry.setText("label");
        parkingTicket_sci_exit.setText("label");
        parkingTicket_sci_duration.setText("label");
        parkingTicket_sci_total.setText("0$");
    }

    public void setReset(){
        clearExitAndPayForm();
    }

    public void setupOwnerSearch() {
        parkingTicket_name.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.length() >= 3) { // after 3 characters
                List<String> plates = customerService.getNumberPlatesByName(newValue);

                parkingTicket_plate.setItems(FXCollections.observableArrayList(plates));
                parkingTicket_subs.getItems().clear(); // clear subscriptions until plate selected
            }
        });
        parkingTicket_plate.setOnAction(event -> {
            String selectedPlate = parkingTicket_plate.getValue();
            if (selectedPlate != null && !selectedPlate.isEmpty()) {
                String subscription = customerService.getSubscriptionByPlate(selectedPlate);

                if (subscription != null) {
                    parkingTicket_subs.setItems(FXCollections.observableArrayList(subscription));
                    parkingTicket_subs.getSelectionModel().selectFirst(); // auto-select
                }
            }
        });
    }

    public void handleSelectCustomer() {
        String selectedPlate = parkingTicket_plate.getValue().toString();
        if (selectedPlate == null) {
            showAlert(Alert.AlertType.WARNING, "Warning", "Please select a plate first.");
            return;
        }

        Customer customer = customerService.getCustomerByPlate(selectedPlate);
        ParkingSession session = parkingSessionService.getSessionByPlate(selectedPlate);

        if (customer != null && session != null) {
            parkingTicket_sci_name.setText(customer.getName());
            parkingTicket_sci_plate.setText(customer.getNumberPlate());
            parkingTicket_sci_spot.setText(String.valueOf(session.getSpotId()));
            parkingTicket_sci_type.setText(customer.getTypeOfVehicle().name());
            parkingTicket_sci_subs.setText(customer.getHasSubscription().name());
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            String formattedCheckIn = session.getCheckInTime().format(formatter);
            parkingTicket_sci_entry.setText(formattedCheckIn);

            if (session.getCheckOutTime() != null) {
                String formattedCheckOut = session.getCheckOutTime().format(formatter);
                parkingTicket_sci_exit.setText(formattedCheckOut);
                java.time.Duration duration = java.time.Duration.between(session.getCheckInTime(), session.getCheckOutTime());
                parkingTicket_sci_duration.setText(duration.toHours() + " H");
                Double total = paymentService.calculateBillAmount(customer, session);
                parkingTicket_sci_total.setText(String.format("%.2f$", total));
            }
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Customer or Session not found.");
        }
    }

    public void handlePayment() {
        String plate = parkingTicket_plate.getValue().toString();
        int spotId = Integer.parseInt(parkingTicket_sci_spot.getText());
        Timestamp exitTime = Timestamp.valueOf(LocalDateTime.now());
        if (plate == null || plate.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Warning", "No customer selected to pay.");
            return;
        }

        boolean paid = paymentService.processPaymentByPlate(plate);
        if (paid) {
            showAlert(Alert.AlertType.INFORMATION, "Payment Successful", "Payment has been registered.");
            customerDAO.updateExit(spotId, exitTime);
            clearExitAndPayForm();
            initializeDashboard();
            updateSpots();
            refreshTable();
            refreshTable1();
            refreshVIPTable();
            loadIncomeChart();
            loadVIPStatistics();
            loadRevenueStatistics();
            loadRevenuePieChart();
            loadRevenueStackedBarChart();
            loadRevenueByDay();
            historyTable();
        } else {
            showAlert(Alert.AlertType.ERROR, "Payment Failed", "Something went wrong while processing payment.");
        }
    }

    //revenue
    public void loadRevenueStatistics(){
        double totalRevenue = paymentService.getTotalRevenue();
        double thisMonthRevenue = paymentService.getRevenueByMonth(YearMonth.now());
        double lastMonthRevenue = paymentService.getRevenueByMonth(YearMonth.now().minusMonths(1));
        double growth = thisMonthRevenue - lastMonthRevenue;
        double avgDailyRevenue = paymentService.getDailyAverageRevenue();
        double vipNowRevenue = paymentService.getVIPRevenue(YearMonth.now());
        double vipLastRevenue = paymentService.getVIPRevenue(YearMonth.now().minusMonths(1));
        double revenueGrowth = paymentService.getRevenueGrowthRate();
        //set values to labels
        money_total.setText(String.format("%.2f $", totalRevenue));
        money_daily.setText(String.format("%.2f $", avgDailyRevenue / YearMonth.now().lengthOfMonth()));
        money_vip.setText(String.format("%.2f $", vipNowRevenue));
        money_growth.setText(String.format("%.2f $", revenueGrowth));
        //calcule the % change
        updatePercentage(money_change_total, thisMonthRevenue, lastMonthRevenue);
        updatePercentage(money_change_vip, vipNowRevenue, vipLastRevenue);
        updatePercentage(money_change_growth, growth, lastMonthRevenue);
    }

    public void loadRevenuePieChart() {
        money_pie.getData().clear();

        Map<String, Double> data = paymentService.getRevenueDistributionByCustomerType();

        for (Map.Entry<String, Double> entry : data.entrySet()) {
            PieChart.Data slice = new PieChart.Data(entry.getKey(), entry.getValue());
            money_pie.getData().add(slice);
        }

        money_pie.setLegendVisible(true);
        money_pie.setLabelsVisible(true);
        money_pie.setTitle("Revenue Distribution");
    }

    public void loadRevenueStackedBarChart() {
        money_bar.getData().clear(); // stacked bar chart

        Map<String, Map<String, Double>> data = paymentService.getRevenueByVehicleAndCustomerType();

        XYChart.Series<String, Number> standardSeries = new XYChart.Series<>();
        standardSeries.setName("Standard");

        XYChart.Series<String, Number> vipSeries = new XYChart.Series<>();
        vipSeries.setName("VIP");

        for (String vehicleType : data.keySet()) {
            Map<String, Double> values = data.get(vehicleType);

            standardSeries.getData().add(new XYChart.Data<>(vehicleType, values.getOrDefault("Standard", 0.0)));
            vipSeries.getData().add(new XYChart.Data<>(vehicleType, values.getOrDefault("VIP", 0.0)));
        }

        money_bar.getData().addAll(standardSeries, vipSeries);
        money_bar.setTitle("Revenue By Vehicle Type");
    }

    public void loadRevenueByDay() {
        money_table.getItems().clear();
        List<RevenueDetail> data = paymentService.getRevenueGroupedByDay();
        money_table.getItems().addAll(data);
    }
    public void loadRevenueByVehicleType(){
        money_table.getItems().clear();
        List<RevenueDetail> data = paymentService.getRevenueByVehicleType();
        money_table.getItems().addAll(data);
    }
    public void onByDayClicked(){
        loadRevenueByDay();
    }
    public void onByVehicleTypeClicked(){
        loadRevenueByVehicleType();
    }

    //history
    public void historyTable() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        List<HistoryEntry> data = customerDAO.getPaidSessionHistory();
        ObservableList<HistoryEntry> historyList = FXCollections.observableArrayList(data);

        // Set column value factories
        customer_name.setCellValueFactory(new PropertyValueFactory<>("name"));
        customer_plate.setCellValueFactory(new PropertyValueFactory<>("numberPlate"));
        customer_type.setCellValueFactory(new PropertyValueFactory<>("type"));
        customer_session.setCellValueFactory(new PropertyValueFactory<>("sessionId"));
        customer_spot.setCellValueFactory(new PropertyValueFactory<>("spotId"));
        customer_subs.setCellValueFactory(new PropertyValueFactory<>("subscription"));

        // Custom format for dates
        customer_entry.setCellValueFactory(cellData -> new SimpleStringProperty(
                cellData.getValue().getCheckIn().format(formatter)));
        customer_exit.setCellValueFactory(cellData -> {
            LocalDateTime checkout = cellData.getValue().getCheckOut();
            return new SimpleStringProperty(
                    checkout != null ? checkout.format(formatter) : "-"
            );
        });



        // Set search filtering
        FilteredList<HistoryEntry> filteredData = new FilteredList<>(historyList, p -> true);
        customer_search.textProperty().addListener((obs, oldValue, newValue) -> {
            filteredData.setPredicate(entry -> {
                if (newValue == null || newValue.isEmpty()) return true;
                String lower = newValue.toLowerCase();
                return entry.getName().toLowerCase().contains(lower)
                        || entry.getNumberPlate().toLowerCase().contains(lower)
                        || entry.getType().toLowerCase().contains(lower);
            });
        });

        SortedList<HistoryEntry> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(customer_table.comparatorProperty());
        customer_table.setItems(sortedData);
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        defaultBtn();
        initializeDashboard();
        updateSpots();
        loadIncomeChart();
        loadVIPStatistics();
        loadRevenueStatistics();
        loadRevenuePieChart();
        loadRevenueStackedBarChart();
        loadRevenueByDay();
        historyTable();
        //combos values
        parking_type.getItems().setAll(Customer.VehicleType.values());
        parking_subs.getItems().setAll(Customer.SubscriptionType.values());
        //columns values
        parking_col_name.setCellValueFactory(new PropertyValueFactory<>("name"));
        parking_col_plate.setCellValueFactory(new PropertyValueFactory<>("numberPlate"));
        parking_col_tel.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        parking_col_type.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTypeOfVehicle().name()));
        parking_col_subs.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getHasSubscription().name()));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        parking_col_entry.setCellValueFactory(c -> {
            LocalDateTime date = c.getValue().getSubscriptionStartDate();
            return new SimpleStringProperty(date != null ? date.format(formatter) : "");
        });
        //reload and search through the table and load the data into the table
        refreshTable();
        refreshTable1();
        parking_table.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) { // single-click to select
                Customer selected = parking_table.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    parking_name.setText(selected.getName());
                    parking_plate.setText(selected.getNumberPlate());
                    parking_tel.setText(selected.getPhoneNumber());
                    parking_type.setValue(selected.getTypeOfVehicle());
                    parking_subs.setValue(selected.getHasSubscription());
                    parking_entry.setValue(selected.getSubscriptionStartDate().toLocalDate());
                }
            }
        });
        //reload the data to the vip table
        refreshVIPTable();
        vip_customer.setCellValueFactory(new PropertyValueFactory<>("name"));
        vip_plate.setCellValueFactory(new PropertyValueFactory<>("numberPlate"));
        vip_subs.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getHasSubscription().name())
        );
        // Status column: Active if expiry date is in the future
        vip_status.setCellValueFactory(c -> {
            Customer.SubscriptionType type = c.getValue().getHasSubscription();
            LocalDateTime start = c.getValue().getSubscriptionStartDate();
            LocalDateTime expiry = switch (type) {
                case WEEKLY -> start.plusWeeks(1);
                case MONTHLY -> start.plusMonths(1);
                case YEARLY -> start.plusYears(1);
                default -> start; // NONE or unexpected value
            };
            boolean isActive = expiry.isAfter(LocalDateTime.now());
            return new SimpleStringProperty(isActive ? "Active" : "Expired");
        });
        // Expiring date column
        vip_col_expiring.setCellValueFactory(c -> {
            Customer.SubscriptionType type = c.getValue().getHasSubscription();
            LocalDateTime start = c.getValue().getSubscriptionStartDate();
            LocalDateTime expiry = switch (type) {
                case WEEKLY -> start.plusWeeks(1);
                case MONTHLY -> start.plusMonths(1);
                case YEARLY -> start.plusYears(1);
                default -> null;
            };
            return new SimpleStringProperty(expiry != null ? expiry.toLocalDate().toString() : "");
        });
        //exit & pay
        setupOwnerSearch();
        //revenue
        money_col_date.setCellValueFactory(new PropertyValueFactory<>("label"));
        money_col_total.setCellValueFactory(new PropertyValueFactory<>("totalRevenue"));
        money_col_standard.setCellValueFactory(new PropertyValueFactory<>("standard"));
        money_col_vip.setCellValueFactory(new PropertyValueFactory<>("vip"));
        money_col_occupancy.setCellValueFactory(new PropertyValueFactory<>("occupancy"));
        money_col_performance.setCellValueFactory(new PropertyValueFactory<>("performance"));
    }
}