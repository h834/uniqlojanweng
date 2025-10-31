package y8;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreSelectionLocal.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f36724a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final tr.a<a> f36725b;

    public b(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.f36724a = sharedPreferences;
        tr.a<a> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f36725b = D;
    }

    public final void a() {
        SharedPreferences.Editor edit = this.f36724a.edit();
        c cVar = c.O2O;
        edit.remove(cVar.getKeyStoreId6()).remove(cVar.getKeyStoreName()).remove(cVar.getKeyStoreSelectionType()).remove(cVar.getKeyLastUpdatedTime()).apply();
        this.f36725b.c(new a("", null, null, null));
    }

    @NotNull
    public final a b() {
        c cVar = c.O2O;
        String keyStoreId6 = cVar.getKeyStoreId6();
        SharedPreferences sharedPreferences = this.f36724a;
        String str = "";
        String string = sharedPreferences.getString(keyStoreId6, "");
        if (string != null) {
            str = string;
        }
        d dVar = null;
        String string2 = sharedPreferences.getString(cVar.getKeyStoreName(), null);
        String string3 = sharedPreferences.getString(cVar.getKeyStoreSelectionType(), null);
        if (string3 != null) {
            dVar = d.valueOf(string3);
        }
        return new a(str, string2, dVar, Long.valueOf(sharedPreferences.getLong(cVar.getKeyLastUpdatedTime(), 0L)));
    }

    public final void c(a aVar) {
        boolean z10;
        String str;
        long j10;
        String str2 = aVar.f36720a;
        if (str2 != null && str2.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return;
        }
        SharedPreferences.Editor edit = this.f36724a.edit();
        c cVar = c.O2O;
        SharedPreferences.Editor putString = edit.putString(cVar.getKeyStoreId6(), str2).putString(cVar.getKeyStoreName(), aVar.f36721b);
        String keyStoreSelectionType = cVar.getKeyStoreSelectionType();
        d dVar = aVar.f36722c;
        if (dVar != null) {
            str = dVar.name();
        } else {
            str = null;
        }
        SharedPreferences.Editor putString2 = putString.putString(keyStoreSelectionType, str);
        String keyLastUpdatedTime = cVar.getKeyLastUpdatedTime();
        Long l10 = aVar.f36723d;
        if (l10 != null) {
            j10 = l10.longValue();
        } else {
            j10 = 0;
        }
        putString2.putLong(keyLastUpdatedTime, j10).apply();
        this.f36725b.c(aVar);
    }
}
