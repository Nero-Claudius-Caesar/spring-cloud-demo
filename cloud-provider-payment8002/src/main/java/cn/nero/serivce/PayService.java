package cn.nero.serivce;

import cn.nero.domain.Pay;
import cn.nero.mapper.PayMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/7
 */
@Service
public class PayService {

    @Resource
    private PayMapper payMapper;

    public int add(Pay pay) {
        return payMapper.insert(pay);
    }

    public int delete(Integer id) {
        return payMapper.deleteById(id);
    }

    public int update(Pay pay) {
        return payMapper.updateById(pay);
    }

    public Pay getById(Integer id) {
        return payMapper.selectById(id);
    }

    public List<Pay> getAll() {
        return payMapper.selectList(null);
    }

}
