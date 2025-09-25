package bai7.service.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import bai7.entity.Share;
import bai7.repository.ShareRepository;
import bai7.service.ShareService;

@Service
public class ShareServiceImpl implements ShareService {
    @Autowired
    ShareRepository shareRepository;

    @Override
    public List<Share> findAll() {
        return shareRepository.findAll();
    }

    @Override
    public Optional<Share> findById(Integer shareId) {
        return shareRepository.findById(shareId);
    }

    @Override
    public Share save(Share share) {
        return shareRepository.save(share);
    }

    @Override
    public void deleteById(Integer shareId) {
        shareRepository.deleteById(shareId);
    }

    @Override
    public Page<Share> findAll(Pageable pageable) {
        return shareRepository.findAll(pageable);
    }
}
