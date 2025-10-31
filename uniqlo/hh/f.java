package hh;

import android.net.Uri;
import hh.d;
import java.net.URL;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RemoteSettingsFetcher.kt */
/* loaded from: classes2.dex */
public final class f implements a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final fh.b f15810a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f15811b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f15812c;

    public f(fh.b appInfo, CoroutineContext blockingDispatcher) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        Intrinsics.checkNotNullParameter("firebase-settings.crashlytics.com", "baseUrl");
        this.f15810a = appInfo;
        this.f15811b = blockingDispatcher;
        this.f15812c = "firebase-settings.crashlytics.com";
    }

    public static final URL b(f fVar) {
        fVar.getClass();
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority(fVar.f15812c).appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        fh.b bVar = fVar.f15810a;
        Uri.Builder appendPath2 = appendPath.appendPath(bVar.f13853a).appendPath("settings");
        fh.a aVar = bVar.f13858f;
        return new URL(appendPath2.appendQueryParameter("build_version", aVar.f13833c).appendQueryParameter("display_version", aVar.f13832b).build().toString());
    }

    @Override // hh.a
    public final Object a(@NotNull Map map, @NotNull d.b bVar, @NotNull d.c cVar, @NotNull d.a aVar) {
        Object d5 = ws.h.d(aVar, this.f15811b, new e(this, map, bVar, cVar, null));
        if (d5 == ds.a.COROUTINE_SUSPENDED) {
            return d5;
        }
        return Unit.f21786a;
    }
}
