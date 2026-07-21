import SearchBar from "../components/SearchBar";
import OrderTable from "../components/OrderTable";
import OrderForm from "../components/OrderForm";
import { useEffect, useState } from "react";
import type { Order } from "../types/Order";
import type { OrderSearchRequest } from "../types/OrderSearchRequest";
import "../styles/Home.css";


import { getAllOrders } from "../api/orderApi";
import { searchOrders } from "../api/orderApi";

function Home() {
    const [orders, setOrders] = useState<Order[]>([]);
    const [selectedOrder, setSelectedOrder] = useState<Order | null>(null);

    const loadOrders = () => {
        getAllOrders()
            .then((response) => {
                setOrders(response.data.content);
            });
    };
    useEffect(() => {
        loadOrders();
    }, []);

    const handleSearch = (search: OrderSearchRequest) => {

        searchOrders(search)
            .then((response) => {
                setOrders(response.data.content);
            });

    };


    return (
        <div className="container">
            <h1>Order Management System</h1>
            <SearchBar onSearch={handleSearch}/>
            <p>Total Orders : {orders.length}</p>
            <OrderForm onOrderCreated={loadOrders} selectedOrder={selectedOrder} clearSelectedOrder={() => setSelectedOrder(null)} />
            <OrderTable orders={orders} onDelete={loadOrders} onEdit={setSelectedOrder} />
            <footer className="footer">
                Order Management System © 2026
            </footer>
        </div>


    );
}

export default Home;