package enumex;


public enum AccountStatus {
    
    NEW("NEW", "New"),
    ACTIVATED("ACTIVATED", "Activated"),
    CLOSED("CLOSED", "Closed");
    
    AccountStatus(String type, String description) {
            this.type = type;
            this.description = description;
        }

        private static final AccountStatus[] values = values();
        
        public String getType() {
            return type;
        }

        public String getDescription() {
            return description;
        }
        
        private String type;
        private String description;
        
        /**
         * Method to get the enum object for the given status.
         * 
         * @param type
         * @return Account Status
         */
        public static AccountStatus getType(String type) {
            AccountStatus enumValue = null;
            if (type != null) {
                for (AccountStatus value : values) {
                    if (value.getType().equalsIgnoreCase(type)) {
                        enumValue = value;
                        break;
                    }
                }
            }
            return enumValue;
        }
  
}
