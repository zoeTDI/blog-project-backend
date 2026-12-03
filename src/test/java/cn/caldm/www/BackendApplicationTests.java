package cn.caldm.www;

import cn.caldm.www.file_context.infrastructure.persistence.mapper.InfraFileConfigMapper;
import cn.caldm.www.system_context.infrastructure.persistence.mapper.InfraConfigMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
@ActiveProfiles("test")
class BackendApplicationTests {

	/**
	 * 启动期会查询数据库的 Mapper，在上下文冒烟测试中 Mock 掉，
	 * 避免测试依赖外部 MySQL。
	 */
	@MockitoBean
	private InfraConfigMapper infraConfigMapper;

	@MockitoBean
	private InfraFileConfigMapper infraFileConfigMapper;

	@Test
	void contextLoads() {
	}

}
