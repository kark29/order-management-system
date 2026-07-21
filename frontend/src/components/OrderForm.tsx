import { useEffect, useState } from "react";
import { createOrder, updateOrder } from "../api/orderApi";
import type { Order } from "../types/Order";

interface OrderFormProps {
    onOrderCreated: () => void;
    selectedOrder: Order | null;
    clearSelectedOrder: () => void;
}

function OrderForm({ onOrderCreated, selectedOrder, clearSelectedOrder }: OrderFormProps) {
    const [customerName, setCustomerName] = useState("");
    const [productName, setProductName] = useState("");
    const [customerEmail, setCustomerEmail] = useState("");
    const [quantity, setQuantity] = useState(0);
    const [price, setPrice] = useState(0);
    const [status, setStatus] = useState("");
    const [message, setMessage] = useState("");

    const clearForm = () => {
        setCustomerName("");
        setCustomerEmail("");
        setProductName("");
        setQuantity(0);
        setPrice(0);
        setStatus("");
    };

    const handleSave = () => {
        const order = {
            customerName,
            customerEmail,
            productName,
            quantity,
            price,
            status
        };

        if (selectedOrder === null) {

            createOrder(order)
                .then(() => {
                    setMessage("✅ Order created successfully!");
                    clearForm();
                    onOrderCreated();
                })
                .catch(() => {
                    setMessage("❌ Failed to create order.");
                });

        } else {

            updateOrder(selectedOrder.id, order)
                .then(() => {
                    setMessage("✅ Order updated successfully!");
                    clearForm();
                    onOrderCreated();
                    clearSelectedOrder();
                })
                .catch(() => {
                    setMessage("❌ Failed to update order.");
                });

        }
    };

    useEffect(() => {
        if (selectedOrder) {
            setCustomerName(selectedOrder.customerName);
            setCustomerEmail(selectedOrder.customerEmail);
            setProductName(selectedOrder.productName);
            setQuantity(selectedOrder.quantity);
            setPrice(selectedOrder.price);
            setStatus(selectedOrder.status);
        }
    }, [selectedOrder]);

    useEffect(() => {

        if (!message) {
            return;
        }

        const timer = setTimeout(() => {
            setMessage("");
        }, 3000);

        return () => clearTimeout(timer);

    }, [message]);

    return (
        <div className="order-form">
            <h2>Add Order</h2>

            {message && (
                <div className="message">
                    {message}
                </div>
            )}

            <div className="form-grid">

                <div className="form-group">
                    <label>Customer Name</label>

                    <input
                        className="form-input"
                        type="text"
                        placeholder="Customer Name"
                        value={customerName}
                        onChange={(e) => setCustomerName(e.target.value)}
                    />
                </div>

                <div className="form-group">
                    <label>Product Name</label>
                    <input
                        className="form-input"
                        type="text"
                        placeholder="Product Name"
                        value={productName}
                        onChange={(e) => setProductName(e.target.value)}
                    />
                </div>

                <div className="form-group">
                    <label>Customer Email</label>
                    <input
                        className="form-input"
                        type="text"
                        placeholder="Customer Email"
                        value={customerEmail}
                        onChange={(e) => setCustomerEmail(e.target.value)}
                    />
                </div>

                <div className="form-group">
                    <label>Quantity</label>
                    <input
                        className="form-input"
                        type="integer"
                        placeholder="Quantity"
                        value={quantity}
                        onChange={(e) => setQuantity(Number(e.target.value))}
                    />
                </div>


                <div className="form-group">
                    <label>Price</label>
                    <input
                        className="form-input"
                        type="number"
                        placeholder="Price"
                        value={price}
                        onChange={(e) => setPrice(Number(e.target.value))}
                    />
                </div>

                <div className="form-group">
                    <label>Status</label>
                    <select
                        className="form-input"
                        value={status}
                        onChange={(e) => setStatus(e.target.value)}
                    >
                        <option value="">Select Status</option>
                        <option value="PENDING">Pending</option>
                        <option value="PROCESSING">Processing</option>
                        <option value="SHIPPED">Shipped</option>
                        <option value="DELIVERED">Delivered</option>
                        <option value="CANCELLED">Cancelled</option>
                    </select>
                </div>

            </div>

            <button className="save-btn" onClick={handleSave}>{selectedOrder ? "Update Order" : "Save Order"}</button>



        </div>
    );
}

export default OrderForm;