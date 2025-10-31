package co;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.b;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import u9.b1;
import wj.y;

/* compiled from: PersonalCheckoutErrorDialogFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class b extends androidx.fragment.app.n implements ie0 {

    /* renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ int f7573x0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f7574v0;

    /* renamed from: w0, reason: collision with root package name */
    public y f7575w0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PersonalCheckoutErrorDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a DEFAULT = new a("DEFAULT", 0);
        public static final a OFFLINE = new a("OFFLINE", 1);
        public static final a MAINTENANCE = new a("MAINTENANCE", 2);
        public static final a ALREADY_SCAN = new a("ALREADY_SCAN", 3);

        private static final /* synthetic */ a[] $values() {
            return new a[]{DEFAULT, OFFLINE, MAINTENANCE, ALREADY_SCAN};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private a(String str, int i10) {
        }

        @NotNull
        public static fs.a<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: PersonalCheckoutErrorDialogFragment.kt */
    /* renamed from: co.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public /* synthetic */ class C0094b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7576a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.OFFLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f7576a = iArr;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f7574v0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f7575w0 = (y) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, y.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        String str;
        int i10;
        Bundle bundle2 = this.f3302i;
        String str2 = "DEFAULT";
        if (bundle2 != null) {
            str = bundle2.getString("ARG_ERROR_TYPE", "DEFAULT");
        } else {
            str = null;
        }
        if (str != null) {
            str2 = str;
        }
        a valueOf = a.valueOf(str2);
        int i11 = 1;
        if (C0094b.f7576a[valueOf.ordinal()] == 1) {
            i10 = R.string.text_no_network_connection;
        } else {
            i10 = R.string.text_app_error_general;
        }
        b.a aVar = new b.a(g0(), R.style.CustomDialog);
        aVar.b(R.string.text_error_failed_get_current_store);
        aVar.a(i10);
        androidx.appcompat.app.b create = aVar.setPositiveButton(android.R.string.ok, new b1(this, i11)).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
}
