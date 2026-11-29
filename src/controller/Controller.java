package controller;

import java.util.ArrayList;
import model.*;
import view.ButtonType;
import view.CustomBikeFrame;
import view.MainFrame;

public class Controller {
    private MainFrame view;
    private CustomBikeFrame newBikeType;
    private ButtonType currentLeftMenu = ButtonType.NoChoice;
    
    private ArrayList<Items> mcMenu = new ArrayList<>();
    private ArrayList<Items> accessoriesMenu = new ArrayList<>();
    private ArrayList<Items> currentOrderArray = new ArrayList<>();
    private ArrayList<Order> orderHistory = new ArrayList<>();
    private double costCurrentOrder = 0;

    private int nbrOfOrders = 0;

    public Controller() {
        view = new MainFrame(1000, 500, this);
        loadMenuItems();
        view.enableAllButtons();
        view.disableAddMenuButton();
        view.disableViewSelectedOrderButton();
    }

    private void loadMenuItems() {
        mcMenu.add(new Motorcycles("The shy guy", 350, MCTypes.Naked, Colors.black, Colors.black));
        mcMenu.add(new Motorcycles("The Bruiser", 500, MCTypes.Cruiser, Colors.green, Colors.white));
        mcMenu.add(new Motorcycles("Plain", 800, MCTypes.Touring, Colors.uncolored, Colors.black));

        accessoriesMenu.add(new Accessories("Sidoväska", 600));
        accessoriesMenu.add(new Accessories("Handskar", 950));
        accessoriesMenu.add(new Accessories("Hjälm", 2100));
    };


    private String[] itemListToStrings(ArrayList<Items> items) {
        String[] result = new String[items.size()];

        for (int i = 0; i < items.size(); i++) {
            result[i] = items.get(i).toString();
        }
        return result;
    }

    private String[] orderListToStrings(ArrayList<Order> orders) {
        String[] result = new String[orders.size()];

        for (int i = 0; i < orders.size(); i++) {
            result[i] = orders.get(i).toString();
        }
        return result;
    }

    //This method is called by class MinFrame when a button in teh GUI is pressed
    public void buttonPressed(ButtonType button){

        switch (button) {
            case Add:
                addItemToOrder(view.getSelectionLeftPanel());
                break;

            case Motorcycles:
                setToMotorcycleMenu();
                break;

            case Accessories:
                setToAccessoriesMenu();
                break;

            case CustomMotorcycle:
                addNewMotorcycle();
                break;

            case OrderHistory:
                setToOrderHistoryMenu();
                break;

            case Order:
                placeOrder();
                break;

            case ViewOrder:
                viewSelectedOrder(view.getSelectionLeftPanel());
                break;
        }
    }

    public void addItemToOrder(int selectionIndex) {
        System.out.println("Index selection left panel: " + selectionIndex); //for test purposes  - remove when not needed

        if (selectionIndex != -1){ // if something is selected in the left menu list
            switch (currentLeftMenu) { //This might need to change depending on architecture
                case Motorcycles:
                    currentOrderArray.add(mcMenu.get(selectionIndex));
                    break;
                case Accessories:
                    currentOrderArray.add(accessoriesMenu.get(selectionIndex));
                    break;
            }
            
            costCurrentOrder = 0;
            for (int i = 0; i < currentOrderArray.size(); i++) {
                costCurrentOrder += currentOrderArray.get(i).calculatePrice();
            }

            view.populateRightPanel(itemListToStrings(currentOrderArray)); //update left panel with new item - this takes a shortcut in updating the entire information in the panel not just adds to the end
            view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        }
    }

    public void viewSelectedOrder(int selectionIndex){
        System.out.println("Index selection left panel: " + selectionIndex); //for test purposes  - remove when not needed

        Order currentOrderObject = orderHistory.get(selectionIndex);
        String[] stringfiedItemList = new String[currentOrderObject.getitems().size()];
        stringfiedItemList = itemListToStrings(currentOrderObject.getitems());
        
        if ((selectionIndex != -1) && currentLeftMenu==ButtonType.OrderHistory){
            costCurrentOrder = currentOrderObject.calculateCost();
            view.populateRightPanel(stringfiedItemList); //update left panel with order details - this takes a shortcut in updating the entire information in the panel not just adds to the end
            view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        }
    }

    public void setToMotorcycleMenu() {
        currentLeftMenu = ButtonType.Motorcycles;

        view.populateLeftPanel(itemListToStrings(mcMenu));
        view.populateRightPanel(itemListToStrings(currentOrderArray)); //update left panel with new item - this takes a shortcut in updating the entire information in the panel not just adds to the end
        view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        view.enableAllButtons();
        view.disableMotorcycleMenuButton();
        view.disableViewSelectedOrderButton();
    }

    public void setToAccessoriesMenu() {
        currentLeftMenu = ButtonType.Accessories;

        view.populateLeftPanel(itemListToStrings(accessoriesMenu));
        view.populateRightPanel(itemListToStrings(currentOrderArray)); //update left panel with new item - this takes a shortcut in updating the entire information in the panel not just adds to the end
        view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        view.enableAllButtons();
        view.disablePerUnitItemMenuButton();
        view.disableViewSelectedOrderButton();
    }

    public void setToOrderHistoryMenu() {
        currentLeftMenu = ButtonType.OrderHistory;

        String[] orderListTitles = new String[orderHistory.size()];

        for (int i = 0; i < orderHistory.size(); i++) {
            orderListTitles[i] = "Order: " + orderHistory.get(i).getOrderId() + ", Pris: " + orderHistory.get(i).calculateCost() + "kr";
        }

        view.clearRightPanel();
        view.populateLeftPanel(orderListTitles);
        view.enableAllButtons();
        view.disableAddMenuButton();
        view.disableOrderButton();
    }

    public void addNewMotorcycle() {
        newBikeType = new CustomBikeFrame(this);
        //For grade VG: Add more code to save the new motorcycle and update menu.
        view.enableAllButtons();
    }

    public void placeOrder() {

        if (currentOrderArray.size() == 0) {
            return;
        }

        System.out.println("Pressed Order to create a new order"); //for test purposes - remove when not needed more
        nbrOfOrders++;

        Order newOrder = new Order(nbrOfOrders);
        for (int i = 0; i < currentOrderArray.size(); i++) {
            newOrder.additem(currentOrderArray.get(i));
        }

        orderHistory.add(newOrder);

        view.clearRightPanel(); //Removes information from right panel in GUI
        view.setTextCostLabelRightPanel("TOTAL COST: " + costCurrentOrder);
        view.enableAllButtons();
        view.disableAddMenuButton();
        view.disableViewSelectedOrderButton();
        currentOrderArray.clear();
        
    }


}
