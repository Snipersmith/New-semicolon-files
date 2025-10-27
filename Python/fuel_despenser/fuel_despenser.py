fuels = {
    "Petrol": 650,
    "Diesel": 720,
    "Kerosene": 550
}

def display_fuels():
    print("Available Fuels:")
    for fuel, price in fuels.items():
        print(f"{fuel.title()} : ₦{price}")

def get_fuel_choice():
    fuel_type = input("Enter fuel type: ").lower()
    
    match fuel_type:
        case "petrol" | "diesel" | "kerosene":
            return fuel_type
        case 1:
            print("Invalid fuel type.")
            return None
