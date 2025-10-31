package okhttp3.internal.ws;

import a0.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebSocketExtensions.kt */
@Metadata
/* loaded from: classes2.dex */
public final class WebSocketExtensions {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f26627a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f26628b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f26629c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f26630d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f26631e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f26632f;

    /* compiled from: WebSocketExtensions.kt */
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
    }

    public WebSocketExtensions() {
        this(null, null, false, false, false, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebSocketExtensions)) {
            return false;
        }
        WebSocketExtensions webSocketExtensions = (WebSocketExtensions) obj;
        if (this.f26627a == webSocketExtensions.f26627a && Intrinsics.a(this.f26628b, webSocketExtensions.f26628b) && this.f26629c == webSocketExtensions.f26629c && Intrinsics.a(this.f26630d, webSocketExtensions.f26630d) && this.f26631e == webSocketExtensions.f26631e && this.f26632f == webSocketExtensions.f26632f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode;
        int i10 = 1;
        boolean z10 = this.f26627a;
        int i11 = z10;
        if (z10 != 0) {
            i11 = 1;
        }
        int i12 = i11 * 31;
        int i13 = 0;
        Integer num = this.f26628b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i14 = (i12 + hashCode) * 31;
        boolean z11 = this.f26629c;
        int i15 = z11;
        if (z11 != 0) {
            i15 = 1;
        }
        int i16 = (i14 + i15) * 31;
        Integer num2 = this.f26630d;
        if (num2 != null) {
            i13 = num2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        boolean z12 = this.f26631e;
        int i18 = z12;
        if (z12 != 0) {
            i18 = 1;
        }
        int i19 = (i17 + i18) * 31;
        boolean z13 = this.f26632f;
        if (!z13) {
            i10 = z13 ? 1 : 0;
        }
        return i19 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WebSocketExtensions(perMessageDeflate=");
        sb2.append(this.f26627a);
        sb2.append(", clientMaxWindowBits=");
        sb2.append(this.f26628b);
        sb2.append(", clientNoContextTakeover=");
        sb2.append(this.f26629c);
        sb2.append(", serverMaxWindowBits=");
        sb2.append(this.f26630d);
        sb2.append(", serverNoContextTakeover=");
        sb2.append(this.f26631e);
        sb2.append(", unknownValues=");
        return f.l(sb2, this.f26632f, ')');
    }

    public WebSocketExtensions(Integer num, Integer num2, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f26627a = z10;
        this.f26628b = num;
        this.f26629c = z11;
        this.f26630d = num2;
        this.f26631e = z12;
        this.f26632f = z13;
    }
}
