package xr;

import ac.g;
import android.text.TextUtils;

/* compiled from: BlurFactor.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f36366a;

    /* renamed from: b, reason: collision with root package name */
    public int f36367b;

    /* renamed from: c, reason: collision with root package name */
    public int f36368c;

    /* renamed from: d, reason: collision with root package name */
    public int f36369d;

    /* renamed from: e, reason: collision with root package name */
    public int f36370e;

    public /* synthetic */ b() {
        this.f36368c = 25;
        this.f36369d = 1;
        this.f36370e = 0;
    }

    public static b a(String str) {
        char c10;
        g.c(str.startsWith("Format:"));
        String[] split = TextUtils.split(str.substring(7), ",");
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < split.length; i14++) {
            String p10 = fe.b.p(split[i14].trim());
            p10.getClass();
            switch (p10.hashCode()) {
                case 100571:
                    if (p10.equals("end")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 3556653:
                    if (p10.equals("text")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 109757538:
                    if (p10.equals("start")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 109780401:
                    if (p10.equals("style")) {
                        c10 = 3;
                        break;
                    }
                    break;
            }
            c10 = 65535;
            switch (c10) {
                case 0:
                    i11 = i14;
                    break;
                case 1:
                    i13 = i14;
                    break;
                case 2:
                    i10 = i14;
                    break;
                case 3:
                    i12 = i14;
                    break;
            }
        }
        if (i10 != -1 && i11 != -1 && i13 != -1) {
            return new b(i10, i11, i12, i13, split.length);
        }
        return null;
    }

    public /* synthetic */ b(int i10, int i11, int i12, int i13, int i14) {
        this.f36366a = i10;
        this.f36367b = i11;
        this.f36368c = i12;
        this.f36369d = i13;
        this.f36370e = i14;
    }
}
