package z5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: KeyPath.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public static final e f38065c = new e("COMPOSITION");

    /* renamed from: a, reason: collision with root package name */
    public final List<String> f38066a;

    /* renamed from: b, reason: collision with root package name */
    public f f38067b;

    public e(String... strArr) {
        this.f38066a = Arrays.asList(strArr);
    }

    public final boolean a(int i10, String str) {
        boolean z10;
        boolean z11;
        boolean z12;
        List<String> list = this.f38066a;
        if (i10 >= list.size()) {
            return false;
        }
        if (i10 == list.size() - 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str2 = list.get(i10);
        if (!str2.equals("**")) {
            if (!str2.equals(str) && !str2.equals("*")) {
                z12 = false;
            } else {
                z12 = true;
            }
            if ((!z10 && (i10 != list.size() - 2 || !list.get(list.size() - 1).equals("**"))) || !z12) {
                return false;
            }
            return true;
        }
        if (!z10 && list.get(i10 + 1).equals(str)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            if (i10 != list.size() - 2 && (i10 != list.size() - 3 || !list.get(list.size() - 1).equals("**"))) {
                return false;
            }
            return true;
        }
        if (z10) {
            return true;
        }
        int i11 = i10 + 1;
        if (i11 < list.size() - 1) {
            return false;
        }
        return list.get(i11).equals(str);
    }

    public final int b(int i10, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List<String> list = this.f38066a;
        if (!list.get(i10).equals("**")) {
            return 1;
        }
        if (i10 == list.size() - 1 || !list.get(i10 + 1).equals(str)) {
            return 0;
        }
        return 2;
    }

    public final boolean c(int i10, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List<String> list = this.f38066a;
        if (i10 >= list.size()) {
            return false;
        }
        if (list.get(i10).equals(str) || list.get(i10).equals("**") || list.get(i10).equals("*")) {
            return true;
        }
        return false;
    }

    public final boolean d(int i10, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List<String> list = this.f38066a;
        if (i10 < list.size() - 1 || list.get(i10).equals("**")) {
            return true;
        }
        return false;
    }

    public final String toString() {
        boolean z10;
        StringBuilder sb2 = new StringBuilder("KeyPath{keys=");
        sb2.append(this.f38066a);
        sb2.append(",resolved=");
        if (this.f38067b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        return a0.f.l(sb2, z10, '}');
    }

    public e(e eVar) {
        this.f38066a = new ArrayList(eVar.f38066a);
        this.f38067b = eVar.f38067b;
    }
}
