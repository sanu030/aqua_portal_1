package com.abm.mainet.dms.utility;

import org.springframework.web.multipart.MultipartFile;

public interface IVirusDetector {
	boolean isSafe(MultipartFile fileToScan);
}
