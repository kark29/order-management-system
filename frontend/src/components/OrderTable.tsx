import type { Order } from "../types/Order";
import { deleteOrder } from "../api/orderApi";


interface OrderTableProps {
    orders: Order[];
    onDelete: () => void;
    onEdit: (order: Order) => void;
}

function OrderTable({ orders, onDelete, onEdit }: OrderTableProps) {


    const handleDelete = (id: number) => {
        const confirmed = window.confirm(
            "Are you sure you want to delete this order?"
        );

        if (!confirmed) {
            return;
        }

        deleteOrder(id)
            .then(() => {
                onDelete();
            });
    };

    return (
        <div className="table-container">

            <h2>Order List</h2>

            <table className="order-table" border={1} cellPadding={10}>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Customer</th>
                        <th>Product</th>
                        <th>Quantity</th>
                        <th>Price</th>
                        <th>Status</th>
                    </tr>
                </thead>

                <tbody>
                    {orders.map((order: any) => (
                        <tr key={order.id}>
                            <td>{order.id}</td>
                            <td>{order.customerName}</td>
                            <td>{order.productName}</td>
                            <td>{order.quantity}</td>
                            <td>{order.price}</td>
                            <td>{order.status}</td>

                            <td>
                                <div className="action-buttons">
                                    <button className="edit-btn" onClick={() => onEdit(order)}>
                                        Edit
                                    </button>

                                    <button className="delete-btn" onClick={() => handleDelete(order.id)}>
                                        Delete
                                    </button>
                                </div>
                            </td>

                        </tr>

                    ))}
                </tbody>
            </table>
        </div >
    );
}

export default OrderTable;