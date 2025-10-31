package b8;

import android.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import k9.o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.r;
import lh.m;
import org.json.JSONObject;
import yq.j;
import yq.k;

/* compiled from: BoxExt.kt */
/* loaded from: classes.dex */
public final class a implements k, j, dagger.android.a, m {

    /* renamed from: a, reason: collision with root package name */
    public static final a f6662a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final a f6663b = new a();

    @Override // yq.j
    public Object apply(Object obj) {
        o it = (o) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        byte[] decode = Base64.decode((String) r.L(it.a(), new String[]{"."}).get(1), 8);
        Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
        Intrinsics.checkNotNullParameter(decode, "<this>");
        return new JSONObject(new String(decode, Charsets.UTF_8)).getString("sub");
    }

    @Override // dagger.android.a
    public /* bridge */ /* synthetic */ void f(Object obj) {
    }

    @Override // yq.k
    public boolean test(Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isEmpty();
    }

    @Override // lh.m
    public Object w() {
        return new LinkedHashMap();
    }
}
