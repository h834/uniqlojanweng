package th;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.List;
import java.util.Map;
import sh.j;
import sh.k;
import sh.l;
import sh.m;
import sh.n;
import yb.q3;
import zh.e;

/* compiled from: AztecReader.java */
/* loaded from: classes2.dex */
public final class b implements j {
    @Override // sh.j
    public final k a(q3 q3Var) {
        return b(q3Var, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005f A[LOOP:0: B:24:0x005d->B:25:0x005f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    @Override // sh.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k b(q3 q3Var, Map<sh.b, ?> map) {
        m[] mVarArr;
        m[] mVarArr2;
        FormatException formatException;
        m[] mVarArr3;
        List<byte[]> list;
        String str;
        n nVar;
        vh.a aVar = new vh.a(q3Var.e());
        e eVar = null;
        try {
            a a10 = aVar.a(false);
            mVarArr = (m[]) a10.f37226c;
            try {
                mVarArr2 = mVarArr;
                formatException = null;
                eVar = new uh.a().a(a10);
                e = null;
            } catch (FormatException e10) {
                e = e10;
                mVarArr2 = mVarArr;
                formatException = e;
                e = null;
                if (eVar == null) {
                }
                mVarArr3 = mVarArr2;
                if (map != null) {
                    while (r9 < r0) {
                    }
                }
                String str2 = eVar.f38392b;
                byte[] bArr = eVar.f38391a;
                sh.a aVar2 = sh.a.AZTEC;
                System.currentTimeMillis();
                k kVar = new k(str2, bArr, mVarArr3, aVar2, 0);
                list = eVar.f38393c;
                if (list != null) {
                }
                str = eVar.f38394d;
                if (str != null) {
                }
                return kVar;
            } catch (NotFoundException e11) {
                e = e11;
                mVarArr2 = mVarArr;
                formatException = null;
                if (eVar == null) {
                }
                mVarArr3 = mVarArr2;
                if (map != null) {
                }
                String str22 = eVar.f38392b;
                byte[] bArr2 = eVar.f38391a;
                sh.a aVar22 = sh.a.AZTEC;
                System.currentTimeMillis();
                k kVar2 = new k(str22, bArr2, mVarArr3, aVar22, 0);
                list = eVar.f38393c;
                if (list != null) {
                }
                str = eVar.f38394d;
                if (str != null) {
                }
                return kVar2;
            }
        } catch (FormatException e12) {
            e = e12;
            mVarArr = null;
        } catch (NotFoundException e13) {
            e = e13;
            mVarArr = null;
        }
        if (eVar == null) {
            try {
                a a11 = aVar.a(true);
                mVarArr2 = (m[]) a11.f37226c;
                eVar = new uh.a().a(a11);
            } catch (FormatException | NotFoundException e14) {
                if (e == null) {
                    if (formatException != null) {
                        throw formatException;
                    }
                    throw e14;
                }
                throw e;
            }
        }
        mVarArr3 = mVarArr2;
        if (map != null && (nVar = (n) map.get(sh.b.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (m mVar : mVarArr3) {
                nVar.a(mVar);
            }
        }
        String str222 = eVar.f38392b;
        byte[] bArr22 = eVar.f38391a;
        sh.a aVar222 = sh.a.AZTEC;
        System.currentTimeMillis();
        k kVar22 = new k(str222, bArr22, mVarArr3, aVar222, 0);
        list = eVar.f38393c;
        if (list != null) {
            kVar22.b(l.BYTE_SEGMENTS, list);
        }
        str = eVar.f38394d;
        if (str != null) {
            kVar22.b(l.ERROR_CORRECTION_LEVEL, str);
        }
        return kVar22;
    }

    @Override // sh.j
    public final void reset() {
    }
}
