package c8;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteAllPrefernceImpl.kt */
/* loaded from: classes.dex */
public final class d implements c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f7230a;

    public d(@NotNull SharedPreferences defaultPreferences) {
        Intrinsics.checkNotNullParameter(defaultPreferences, "defaultPreferences");
        this.f7230a = defaultPreferences;
    }

    @Override // c8.c
    @NotNull
    public final List<String> a() {
        List<String> list = null;
        String string = this.f7230a.getString("favorite_all", null);
        if (string != null) {
            list = kotlin.text.r.L(string, new String[]{","});
        }
        if (list == null) {
            return zr.b0.f39229a;
        }
        return list;
    }

    @Override // c8.c
    public final void b() {
        SharedPreferences.Editor edit = this.f7230a.edit();
        edit.putString("favorite_all", null);
        edit.apply();
    }

    @Override // c8.c
    public final void c(@NotNull ArrayList l2Ids) {
        Intrinsics.checkNotNullParameter(l2Ids, "l2Ids");
        e(zr.z.q(zr.z.D(l2Ids, a())));
    }

    @Override // c8.c
    public final void d(@NotNull ArrayList l2Ids) {
        Intrinsics.checkNotNullParameter(l2Ids, "l2Ids");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(a());
        arrayList.removeAll(l2Ids);
        e(arrayList);
    }

    public final void e(@NotNull List<String> l2Ids) {
        Intrinsics.checkNotNullParameter(l2Ids, "l2Ids");
        String z10 = zr.z.z(l2Ids, ",", null, null, null, 62);
        SharedPreferences.Editor edit = this.f7230a.edit();
        edit.putString("favorite_all", z10);
        edit.apply();
    }
}
