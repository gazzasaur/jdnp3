/**
 * Copyright 2016 Graeme Farquharson
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.sf.jdnp3.dnp3.stack.layer.datalink.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import net.sf.jdnp3.test.util.list.RandomByteListUtils;

public class DataLinkFrameTest {
	private List<Byte> randomData;
	private DataLinkFrameHeader dataLinkFrameHeader;
	
	@BeforeEach
	public void setup() {
		randomData = RandomByteListUtils.create();
		dataLinkFrameHeader = new DataLinkFrameHeader();
	}
	
	@Test
	public void testHeaderValue() {
		DataLinkFrame subject = new DataLinkFrame();
		assertThat(subject.getDataLinkFrameHeader()).isNotNull();
		subject.setDataLinkFrameHeader(dataLinkFrameHeader);
		assertThat(subject.getDataLinkFrameHeader()).isSameAs(dataLinkFrameHeader);
	}
	
	@Test
	public void testDataInitialValue() {
		DataLinkFrame subject = new DataLinkFrame();
		assertThat(subject.getData()).isNotNull();
		assertThat(subject.getData().size()).isEqualTo(0);
		assertThat(subject.getData().getClass().getCanonicalName()).isEqualTo("java.util.Collections.UnmodifiableRandomAccessList");
	}
	
	@Test
	public void testDataNewValue() {
		DataLinkFrame subject = new DataLinkFrame();
		subject.setData(randomData);
		assertThat(subject.getData()).isEqualTo(randomData);
		assertThat(subject.getData().size()).isEqualTo(randomData.size());
		assertThat(subject.getData()).isNotSameAs(randomData);
		assertThat(subject.getData().getClass().getCanonicalName()).isEqualTo("java.util.Collections.UnmodifiableRandomAccessList");
		RandomByteListUtils.randomise(randomData);
		assertThat(subject.getData()).isNotEqualTo(randomData);
	}
}
