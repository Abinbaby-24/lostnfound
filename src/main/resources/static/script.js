// JavaScript for Lost and Found System

document.addEventListener('DOMContentLoaded', function() {
    // Auto-focus search input
    const searchInput = document.querySelector('input[name="keyword"]');
    if (searchInput) {
        searchInput.focus();
    }
    
    // Confirm before deleting items
    const deleteButtons = document.querySelectorAll('form[action*="delete"] button');
    deleteButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            if (!confirm('Are you sure you want to delete this item? This action cannot be undone.')) {
                e.preventDefault();
            }
        });
    });
    
    // Confirm before claiming items
    const claimButtons = document.querySelectorAll('form[action*="claim"] button');
    claimButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            if (!confirm('Are you sure you want to claim this item? Please ensure it belongs to you.')) {
                e.preventDefault();
            }
        });
    });
    
    // Form validation
    const forms = document.querySelectorAll('form');
    forms.forEach(form => {
        form.addEventListener('submit', function(e) {
            const requiredFields = form.querySelectorAll('[required]');
            let valid = true;
            
            requiredFields.forEach(field => {
                if (!field.value.trim()) {
                    valid = false;
                    field.classList.add('is-invalid');
                } else {
                    field.classList.remove('is-invalid');
                }
            });
            
            if (!valid) {
                e.preventDefault();
                alert('Please fill in all required fields.');
            }
        });
    });
    
    // Auto-resize textareas
    const textareas = document.querySelectorAll('textarea');
    textareas.forEach(textarea => {
        textarea.addEventListener('input', function() {
            this.style.height = 'auto';
            this.style.height = (this.scrollHeight) + 'px';
        });
    });
    
    // Highlight new items (if needed)
    function highlightNewItems() {
        const items = document.querySelectorAll('tbody tr');
        items.forEach((item, index) => {
            if (index < 3) { // Highlight first 3 items as "new"
                item.classList.add('highlight-new');
            }
        });
    }
    
    highlightNewItems();
    
    // Search functionality enhancement
    const searchForm = document.querySelector('form[action*="search"]');
    if (searchForm) {
        searchForm.addEventListener('submit', function(e) {
            const keyword = this.querySelector('input[name="keyword"]').value.trim();
            if (keyword.length < 2) {
                e.preventDefault();
                alert('Please enter at least 2 characters to search.');
            }
        });
    }
});

// Utility functions
const LostFoundUtils = {
    // Format date
    formatDate: function(dateString) {
        const options = { 
            year: 'numeric', 
            month: 'short', 
            day: 'numeric',
            hour: '2-digit',
            minute: '2-digit'
        };
        return new Date(dateString).toLocaleDateString(undefined, options);
    },
    
    // Copy contact information
    copyContact: function(contactInfo) {
        navigator.clipboard.writeText(contactInfo).then(function() {
            alert('Contact information copied to clipboard!');
        }).catch(function() {
            alert('Failed to copy contact information.');
        });
    },
    
    // Share item
    shareItem: function(itemId) {
        const url = window.location.origin + '/items/' + itemId;
        if (navigator.share) {
            navigator.share({
                title: 'Lost & Found Item',
                text: 'Check out this item on Lost & Found System',
                url: url
            });
        } else {
            // Fallback: copy to clipboard
            navigator.clipboard.writeText(url).then(function() {
                alert('Item link copied to clipboard!');
            });
        }
    }
};

console.log('Lost and Found System JavaScript loaded successfully!');