package op;

import com.google.common.io.BaseEncoding;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;
import np.e3;

/* compiled from: Utils.java */
/* loaded from: classes2.dex */
public final class r {
    static {
        Logger.getLogger(r.class.getName());
    }

    public static byte[][] a(ArrayList arrayList) {
        int size = arrayList.size() * 2;
        byte[][] bArr = new byte[size];
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            pp.d dVar = (pp.d) it.next();
            int i11 = i10 + 1;
            bArr[i10] = dVar.f27902a.r();
            i10 = i11 + 1;
            bArr[i11] = dVar.f27903b.r();
        }
        Logger logger = e3.f24788a;
        int i12 = 0;
        while (i12 < size) {
            byte[] bArr2 = bArr[i12];
            int i13 = i12 + 1;
            byte[] bArr3 = bArr[i13];
            byte[] bArr4 = e3.f24789b;
            if (e3.a(bArr2, bArr4)) {
                for (byte b9 : bArr3) {
                    if (b9 == 44) {
                        ArrayList arrayList2 = new ArrayList(size + 10);
                        for (int i14 = 0; i14 < i12; i14++) {
                            arrayList2.add(bArr[i14]);
                        }
                        while (i12 < size) {
                            byte[] bArr5 = bArr[i12];
                            byte[] bArr6 = bArr[i12 + 1];
                            if (!e3.a(bArr5, bArr4)) {
                                arrayList2.add(bArr5);
                                arrayList2.add(bArr6);
                            } else {
                                int i15 = 0;
                                for (int i16 = 0; i16 <= bArr6.length; i16++) {
                                    if (i16 == bArr6.length || bArr6[i16] == 44) {
                                        byte[] a10 = BaseEncoding.f9810a.a(new String(bArr6, i15, i16 - i15, wd.d.f34168a));
                                        arrayList2.add(bArr5);
                                        arrayList2.add(a10);
                                        i15 = i16 + 1;
                                    }
                                }
                            }
                            i12 += 2;
                        }
                        return (byte[][]) arrayList2.toArray(new byte[0]);
                    }
                }
                bArr[i13] = BaseEncoding.f9810a.a(new String(bArr3, wd.d.f34168a));
            }
            i12 += 2;
        }
        return bArr;
    }
}
