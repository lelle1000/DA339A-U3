package controller;

import java.util.ArrayList;
import model.*;
import view.ButtonType;
import view.CustomBikeFrame;
import view.MainFrame;

/**  
 * The controller of the application. Connects everything to the GUI such as the model classes and etc. 
 * Handles the button presses, keeps track of the menus, the curent order, the order history and updates the GUI accordingly.
 * @author Yehor och Linus
*/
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

    /**
     * Creates the controller, opens the main window, leads menu items and sets the initial state of the buttons.
     * @author Yehor och Linus
    */
    public Controller() {
        view = new MainFrame(1000, 500, this);
        loadMenuItems();
        view.enableAllButtons();
        view.disableAddMenuButton();
        view.disableViewSelectedOrderButton();
    }

    /**
     * Fills the motorcycle and accessory menu with the items that are for sale in the store.
     * @author Yehor och Linus
     */
    private void loadMenuItems() {
        mcMenu.add(new Motorcycles("The shy guy", 350, MCTypes.Naked, Colors.black, Colors.black));
        mcMenu.add(new Motorcycles("The Bruiser", 500, MCTypes.Cruiser, Colors.green, Colors.white));
        mcMenu.add(new Motorcycles("Plain", 800, MCTypes.Touring, Colors.uncolored, Colors.uncolored));

        accessoriesMenu.add(new Accessories("Side bag", 600));
        accessoriesMenu.add(new Accessories("Gloves", 950));
        accessoriesMenu.add(new Accessories("Helmet", 2100));
    };

    /**
     * Converts a list of items into an array of strings which later gets shown in the GUI.
     * @param items
     * @return a string array of the items
     * @author Linus
     */
    private String[] itemListToStrings(ArrayList<Items> items) {
        String[] result = new String[items.size()];

        for (int i = 0; i < items.size(); i++) {
            result[i] = items.get(i).toString();
        }
        return result;
    }

    /**
     * Converts a list of orders into an array of strings. 
     * @param orders
     * @return a string array of orders
     * @author Yehor och Linus
     */
    private String[] orderListToStrings(ArrayList<Order> orders) {
        String[] result = new String[orders.size()];

        for (int i = 0; i < orders.size(); i++) {
            result[i] = orders.get(i).toString();
        }
        return result;
    }


    /**
     * Gets called when a button is pressed in the GUI.
     * Depending on button type, calls a specific method.
     * @param button
     * @author Yehor och Linus
     */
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

    /**
     * Adds the selected item in the left menu to the current order, recalculates the total cost and updates the right panel.
     * Nothing happens if no row is selected.
     * @param selectionIndex
     * @author Yehor och Linus
     */
    public void addItemToOrder(int selectionIndex) {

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

    /**
     * Shows the items and the total cost of the order selected in the order history in the right panel. Only works when the left menu is the order history.
     * @param selectionIndex
     * @author Yehor och Linus
     */
    public void viewSelectedOrder(int selectionIndex){
        if ((selectionIndex != -1) && currentLeftMenu==ButtonType.OrderHistory){

            Order currentOrderObject = orderHistory.get(selectionIndex);
            String[] stringifiedItemList = itemListToStrings(currentOrderObject.getItems());

            double selectedOrderCost = currentOrderObject.calculateCost();
            view.populateRightPanel(stringifiedItemList); //update left panel with order details - this takes a shortcut in updating the entire information in the panel not just adds to the end
            view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(selectedOrderCost)); //set the text to show cost of current order
        }
    }

    /**
     * Switches the left panel to show the motorcycle menu when the motorcycle button is pressed.
     * @author Yehor och Linus
     */
    public void setToMotorcycleMenu() {
        currentLeftMenu = ButtonType.Motorcycles;

        view.populateLeftPanel(itemListToStrings(mcMenu));
        view.populateRightPanel(itemListToStrings(currentOrderArray)); //update left panel with new item - this takes a shortcut in updating the entire information in the panel not just adds to the end
        view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        view.enableAllButtons();
        view.disableMotorcycleMenuButton();
        view.disableViewSelectedOrderButton();
    }

    /**
     * Switches the left panel to show the accessories menu when the accessories button gets pressed.
     * @author Yehor och Linus
     */
    public void setToAccessoriesMenu() {
        currentLeftMenu = ButtonType.Accessories;

        view.populateLeftPanel(itemListToStrings(accessoriesMenu));
        view.populateRightPanel(itemListToStrings(currentOrderArray)); //update left panel with new item - this takes a shortcut in updating the entire information in the panel not just adds to the end
        view.setTextCostLabelRightPanel("Total cost of order: " + String.valueOf(costCurrentOrder)); //set the text to show cost of current order
        view.enableAllButtons();
        view.disablePerUnitItemMenuButton();
        view.disableViewSelectedOrderButton();
    }

    /**
     * Switches the left panel to show the order history and updates the right panel accordingly.
     * @author Yehor och Linus
     */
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

    /**
     * Opens the window where the use can create a custom motorcycle. 
     * @author Yehor och Linus
     */
    public void addNewMotorcycle() {
        newBikeType = new CustomBikeFrame(this);
        //For grade VG: Add more code to save the new motorcycle and update menu.
        view.enableAllButtons();
    }

    /**
     * Places the current order by moving the items in the current order into a new object which is then added to the order history.
     * Lastly clears the current order values as if nothing is selected.
     * @author Yehor och Linus
     */
    public void placeOrder() {

        if (currentOrderArray.size() == 0) {
            return;
        }
        nbrOfOrders++;

        Order newOrder = new Order(nbrOfOrders);
        for (int i = 0; i < currentOrderArray.size(); i++) {
            newOrder.additem(currentOrderArray.get(i));
        }
        costCurrentOrder = 0;

        orderHistory.add(newOrder);
        view.clearRightPanel(); //Removes information from right panel in GUI
        view.setTextCostLabelRightPanel("TOTAL COST: " + costCurrentOrder);
        view.enableAllButtons();
        view.disableAddMenuButton();
        view.disableViewSelectedOrderButton();
        currentOrderArray.clear();

    }


}
