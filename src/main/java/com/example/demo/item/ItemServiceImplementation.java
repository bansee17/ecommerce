package com.example.demo.item;

import com.example.demo.user.Role;
import com.example.demo.user.User;
import com.example.demo.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ItemServiceImplementation implements ItemService {

    private final ItemRepository itemRepository;
    private final UserRepository userRepository;

    @Override
    public Item createItem(Long userId, Item item) {
        User user = validateAdmin(userId);

        item.setCreatedBy(user);
        return itemRepository.save(item);
    }

    @Override
    public Item updateItem(Long userId, Long id, Item item) {
        User user = validateAdmin(userId);

        Item existing = itemRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));

        existing.setName(item.getName());
        existing.setDescription(item.getDescription());
        existing.setPrice(item.getPrice());
        existing.setStock(item.getStock());
        existing.setCategories(item.getCategories());

        return itemRepository.save(existing);
    }

    @Override
    public void deleteItem(Long userId, Long id) {
        validateAdmin(userId);

        if (!itemRepository.existsById(id)) {
            throw new IllegalArgumentException("Item not found");
        }

        itemRepository.deleteById(id);
    }


    @Override
    public Page<Item> getAllItems(String name, String category, Double minPrice, Double maxPrice, Pageable pageable) {
        Specification<Item> spec = ItemSpecification.filter(name, category, minPrice, maxPrice);

        if (pageable == null) {
            pageable = Pageable.unpaged();
        }

        return itemRepository.findAll(spec, pageable);
    }

    @Override
    public Optional<Item> getItemById(Long id) {
        return itemRepository.findById(id);
    }

    private User validateAdmin(Long userId) {
        return userRepository.findByIdAndRole(userId, Role.ADMIN)
                .orElseThrow(() -> new IllegalStateException("Only admins can perform this action"));
    }
}
