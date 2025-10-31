package an;

import an.m;
import android.content.UriMatcher;
import android.net.Uri;
import cn.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomUriParser.kt */
/* loaded from: classes2.dex */
public final class n {
    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        a1 a1Var = a1.AFFILIATE;
        uriMatcher.addURI("www.uniqlo.com", "/*/api/affiliates", a1Var.getId());
        b.c cVar = b.c.f7565a;
        if (!Intrinsics.a(cVar, cVar)) {
            uriMatcher.addURI("prodtest.uniqlo.com", "/*/api/affiliates", a1Var.getId());
        }
    }

    public static final boolean a(@NotNull Uri uri) {
        int i10;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        UriMatcher uriMatcher = m.f1580b;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(uri, "<this>");
        if (Intrinsics.a(uri.getScheme(), "https")) {
            i10 = m.f1582d.match(uri);
        } else {
            i10 = -1;
        }
        if (i10 == a1.AFFILIATE.getId()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (lj.o0.d(r4, new kotlin.text.Regex(r1)).length() > 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
    
        if (lj.o0.d(r4, new kotlin.text.Regex(r1)).length() > 0) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int b(@NotNull UriMatcher uriMatcher, @NotNull Uri uri) {
        String str;
        boolean z10;
        String str2;
        Intrinsics.checkNotNullParameter(uriMatcher, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        int match = uriMatcher.match(uri);
        if (match == -1) {
            if (Intrinsics.a("uq", r1.UQ.getCode())) {
                String uri2 = uri.toString();
                Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
                b.c cVar = b.c.f7565a;
                if (!Intrinsics.a(cVar, cVar)) {
                    str2 = "https://(prodtest|www).uniqlo.com/.*";
                } else {
                    str2 = "https://www.uniqlo.com/.*";
                }
            } else {
                if (Intrinsics.a("uq", r1.PL.getCode())) {
                    String uri3 = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(uri3, "toString(...)");
                    b.c cVar2 = b.c.f7565a;
                    if (!Intrinsics.a(cVar2, cVar2)) {
                        str = "https://(prodtest|www).plst.com/.*";
                    } else {
                        str = "https://www.plst.com/.*";
                    }
                }
                z10 = false;
            }
            if (z10) {
                return a1.IN_APP_MESSAGE.getId();
            }
            return match;
        }
        return match;
    }

    public static final boolean c(@NotNull Uri uri, @NotNull a1 matchId) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(matchId, "matchId");
        UriMatcher uriMatcher = m.f1580b;
        if (m.a.b(uri) == matchId.getId()) {
            return true;
        }
        return false;
    }
}
