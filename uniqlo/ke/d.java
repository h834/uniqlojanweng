package ke;

import com.google.android.gms.common.internal.r;
import java.util.HashSet;
import java.util.Set;
import je.a;
import mp.t;
import xd.x;

/* compiled from: com.google.android.gms:play-services-measurement-api@@22.1.2 */
/* loaded from: classes2.dex */
public final class d implements a {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f20844a;

    /* renamed from: b, reason: collision with root package name */
    public final a.b f20845b;

    public d(xb.a aVar, a.b bVar) {
        this.f20845b = bVar;
        aVar.f35245a.zza(new c(this));
        this.f20844a = new HashSet();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x000e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x000e A[SYNTHETIC] */
    @Override // ke.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Set<String> set) {
        boolean z10;
        HashSet hashSet = this.f20844a;
        hashSet.clear();
        HashSet hashSet2 = new HashSet();
        for (String str : set) {
            if (hashSet2.size() >= 50) {
                break;
            }
            x<String> xVar = b.f20837a;
            boolean z11 = true;
            if (str != null && str.length() != 0) {
                int codePointAt = str.codePointAt(0);
                if (Character.isLetter(codePointAt) || codePointAt == 95) {
                    int length = str.length();
                    int charCount = Character.charCount(codePointAt);
                    while (charCount < length) {
                        int codePointAt2 = str.codePointAt(charCount);
                        if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                            charCount += Character.charCount(codePointAt2);
                        }
                    }
                    z10 = true;
                    if (z10) {
                        if (str != null && str.length() != 0) {
                            int codePointAt3 = str.codePointAt(0);
                            if (Character.isLetter(codePointAt3)) {
                                int length2 = str.length();
                                int charCount2 = Character.charCount(codePointAt3);
                                while (charCount2 < length2) {
                                    int codePointAt4 = str.codePointAt(charCount2);
                                    if (codePointAt4 == 95 || Character.isLetterOrDigit(codePointAt4)) {
                                        charCount2 += Character.charCount(codePointAt4);
                                    }
                                }
                                if (z11) {
                                    String p10 = nd.d.p(str, t.f23589y0, t.A0);
                                    if (p10 != null) {
                                        str = p10;
                                    }
                                    r.j(str);
                                    hashSet2.add(str);
                                }
                            }
                        }
                        z11 = false;
                        if (z11) {
                        }
                    }
                }
            }
            z10 = false;
            if (z10) {
            }
        }
        hashSet.addAll(hashSet2);
    }
}
