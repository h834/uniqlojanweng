package dn;

import android.net.Uri;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.a;
import com.uniqlo.ja.catalogue.util.player.VideoAutoPlayException;
import dn.g;
import f2.b;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConnectionControlDataSource.kt */
/* loaded from: classes2.dex */
public final class a extends e2.a implements HttpDataSource {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final HttpDataSource f12137e;

    /* compiled from: ConnectionControlDataSource.kt */
    /* renamed from: dn.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0164a implements a.InterfaceC0040a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final OkHttpClient f12138a;

        /* renamed from: b, reason: collision with root package name */
        public String f12139b;

        public C0164a(@NotNull OkHttpClient okHttpClient) {
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            this.f12138a = okHttpClient;
        }

        @Override // androidx.media3.datasource.a.InterfaceC0040a
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HttpDataSource a() {
            OkHttpClient okHttpClient = this.f12138a;
            b.a aVar = new b.a(okHttpClient);
            Intrinsics.checkNotNullParameter(aVar, "<set-?>");
            aVar.f13473c = this.f12139b;
            f2.b bVar = new f2.b(okHttpClient, aVar.f13473c, aVar.f13471a);
            Intrinsics.checkNotNullExpressionValue(bVar, "createDataSource(...)");
            return new a(bVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull f2.b dataSource) {
        super(true);
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.f12137e = dataSource;
    }

    @Override // androidx.media3.datasource.a
    public final long a(@NotNull e2.d dataSpec) {
        Intrinsics.checkNotNullParameter(dataSpec, "dataSpec");
        g gVar = g.f12149c;
        if (g.a.a()) {
            return this.f12137e.a(dataSpec);
        }
        throw new VideoAutoPlayException(dataSpec);
    }

    @Override // androidx.media3.datasource.a
    @NotNull
    public final Map<String, List<String>> b() {
        Map<String, List<String>> b9 = this.f12137e.b();
        Intrinsics.checkNotNullExpressionValue(b9, "getResponseHeaders(...)");
        return b9;
    }

    @Override // androidx.media3.datasource.a
    public final void close() {
        this.f12137e.close();
    }

    @Override // androidx.media3.datasource.a
    public final Uri getUri() {
        return this.f12137e.getUri();
    }

    @Override // a2.h
    public final int read(@NotNull byte[] target, int i10, int i11) {
        Intrinsics.checkNotNullParameter(target, "target");
        return this.f12137e.read(target, i10, i11);
    }
}
