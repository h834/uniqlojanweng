package okhttp3;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.g;
import mt.i;
import okhttp3.MediaType;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormBody.kt */
@Metadata
/* loaded from: classes2.dex */
public final class FormBody extends RequestBody {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final MediaType f26011d;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<String> f26012b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<String> f26013c;

    /* compiled from: FormBody.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        public final Charset f26014a = null;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final ArrayList f26015b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final ArrayList f26016c = new ArrayList();
    }

    /* compiled from: FormBody.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    static {
        new Companion(0);
        MediaType.f26047d.getClass();
        f26011d = MediaType.Companion.a("application/x-www-form-urlencoded");
    }

    public FormBody(@NotNull ArrayList encodedNames, @NotNull ArrayList encodedValues) {
        Intrinsics.checkNotNullParameter(encodedNames, "encodedNames");
        Intrinsics.checkNotNullParameter(encodedValues, "encodedValues");
        this.f26012b = Util.x(encodedNames);
        this.f26013c = Util.x(encodedValues);
    }

    @Override // okhttp3.RequestBody
    public final long a() {
        return e(null, true);
    }

    @Override // okhttp3.RequestBody
    @NotNull
    public final MediaType b() {
        return f26011d;
    }

    @Override // okhttp3.RequestBody
    public final void d(@NotNull i sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        e(sink, false);
    }

    public final long e(i iVar, boolean z10) {
        g d5;
        if (z10) {
            d5 = new g();
        } else {
            Intrinsics.c(iVar);
            d5 = iVar.d();
        }
        List<String> list = this.f26012b;
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                d5.N0(38);
            }
            d5.U0(list.get(i10));
            d5.N0(61);
            d5.U0(this.f26013c.get(i10));
            i10 = i11;
        }
        if (z10) {
            long j10 = d5.f23741b;
            d5.M();
            return j10;
        }
        return 0L;
    }
}
