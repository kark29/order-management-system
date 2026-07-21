import { useState } from "react";
import type { OrderSearchRequest } from "../types/OrderSearchRequest";

interface SearchBarProps {
    onSearch: (search: OrderSearchRequest) => void;
}


function SearchBar({ onSearch }: SearchBarProps) {
    const [customerEmail, setCustomerEmail] = useState("");
    const [productName, setProductName] = useState("");
    const [status, setStatus] = useState("");

    const handleSearch = () => {

        onSearch({
            customerEmail,
            productName,
            status
        });

    };

    const handleReset = () => {

        setCustomerEmail("");
        setProductName("");
        setStatus("");

        onSearch({
            customerEmail: "",
            productName: "",
            status: ""
        });

    };

    return (
        <div className="search-container">
            <h2>Search Orders</h2>

            <div className="search-grid">

                <div className="form-group">
                    <label>Customer Email</label>
                    <input
                        className="form-input"
                        value={customerEmail}
                        onChange={(e) => setCustomerEmail(e.target.value)}
                    />
                </div>

                <div className="form-group">
                    <label>Product Name</label>
                    <input
                        className="form-input"
                        value={productName}
                        onChange={(e) => setProductName(e.target.value)}
                    />
                </div>

                <div className="form-group">
                    <label>Status</label>

                    <select
                        className="form-input"
                        value={status}
                        onChange={(e) => setStatus(e.target.value)}
                    >
                        <option value="">All</option>
                        <option value="PENDING">Pending</option>
                        <option value="PROCESSING">Processing</option>
                        <option value="SHIPPED">Shipped</option>
                        <option value="DELIVERED">Delivered</option>
                        <option value="CANCELLED">Cancelled</option>
                    </select>
                </div>

            </div>

            <div className="search-buttons">

                <button
                    className="save-btn"
                    onClick={handleSearch}
                >
                    Search
                </button>

                <button
                    className="reset-btn"
                    onClick={handleReset}
                >
                    Reset
                </button>

            </div>

        </div>
    );
}

export default SearchBar;