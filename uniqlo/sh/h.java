package sh;

import java.util.HashMap;
import yb.x1;

/* compiled from: MultiFormatWriter.java */
/* loaded from: classes2.dex */
public final class h implements o {

    /* compiled from: MultiFormatWriter.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30815a;

        static {
            int[] iArr = new int[sh.a.values().length];
            f30815a = iArr;
            try {
                iArr[sh.a.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30815a[sh.a.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30815a[sh.a.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30815a[sh.a.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30815a[sh.a.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30815a[sh.a.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f30815a[sh.a.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f30815a[sh.a.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f30815a[sh.a.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f30815a[sh.a.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f30815a[sh.a.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f30815a[sh.a.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f30815a[sh.a.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // sh.o
    public final zh.b e(String str, sh.a aVar, int i10, int i11, HashMap hashMap) {
        o lVar;
        int i12 = 0;
        switch (a.f30815a[aVar.ordinal()]) {
            case 1:
                lVar = new hi.l(i12);
                break;
            case 2:
                lVar = new hi.l(1);
                break;
            case 3:
                lVar = new hi.j();
                break;
            case 4:
                lVar = new x1(5);
                break;
            case 5:
                lVar = new ci.b(2);
                break;
            case 6:
                lVar = new hi.f();
                break;
            case 7:
                lVar = new hi.h();
                break;
            case 8:
                lVar = new hi.d();
                break;
            case 9:
                lVar = new hi.n();
                break;
            case 10:
                lVar = new rg.b();
                break;
            case 11:
                lVar = new hi.b();
                break;
            case 12:
                lVar = new ci.b(i12);
                break;
            case 13:
                lVar = new o1.d(27);
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(aVar)));
        }
        return lVar.e(str, aVar, i10, i11, hashMap);
    }
}
