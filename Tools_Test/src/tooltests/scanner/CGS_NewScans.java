package tooltests.scanner;

import tools.scanner.list.ScanLiil;
import tools.scanner.list.ScanLip;
import tools.scanner.list.ScanLp3;
import tools.scanner.list.ScanLpi;
import tools.scanner.list.ScanMid;
import tools.scanner.list.ScanMii;
import tools.scanner.list.ScanMil;
import tools.scanner.list.ScanMili;
import tools.scanner.list.ScanMils;
import tools.scanner.list.ScanMis;
import tools.scanner.list.ScanMsd;
import tools.scanner.list.ScanMsl;
import tools.scanner.list.ScanMsli;
import tools.scanner.list.ScanMsls;
import tools.scanner.list.ScanMss;

// read (with the number of elements), readRaw (until an empty line), readLine for lists
public class CGS_NewScans {
	public static void main(String[] args) {
		System.out.println("Lp3: " + ScanLp3.read() + " " + ScanLp3.readRaw() + " " + ScanLp3.readLine());
		System.out.println("Lip: " + ScanLip.read() + " " + ScanLip.readRaw() + " " + ScanLip.readLine());
		System.out.println("Lpi: " + ScanLpi.read() + " " + ScanLpi.readRaw() + " " + ScanLpi.readLine());
		System.out.println("Liil: " + ScanLiil.read() + " " + ScanLiil.readRaw() + " " + ScanLiil.readLine());
		System.out.println("Mii: " + ScanMii.read() + " " + ScanMii.readRaw());
		System.out.println("Mil: " + ScanMil.read() + " " + ScanMil.readRaw());
		System.out.println("Mid: " + ScanMid.read() + " " + ScanMid.readRaw());
		System.out.println("Mis: " + ScanMis.read() + " " + ScanMis.readRaw());
		System.out.println("Msl: " + ScanMsl.read() + " " + ScanMsl.readRaw());
		System.out.println("Msd: " + ScanMsd.read() + " " + ScanMsd.readRaw());
		System.out.println("Mss: " + ScanMss.read() + " " + ScanMss.readRaw());
		System.out.println("Mili: " + ScanMili.read() + " " + ScanMili.readRaw());
		System.out.println("Mils: " + ScanMils.read() + " " + ScanMils.readRaw());
		System.out.println("Msli: " + ScanMsli.read() + " " + ScanMsli.readRaw());
		System.out.println("Msls: " + ScanMsls.read() + " " + ScanMsls.readRaw());
	}
}
