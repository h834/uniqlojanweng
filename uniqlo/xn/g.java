package xn;

import ag.x;
import an.i;
import an.o1;
import an.p;
import an.r;
import an.s;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Window;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.n;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import h1.v;
import hj.j;
import ij.fj;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationDialogFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class g extends n implements ie0 {

    @NotNull
    public static final a D0;
    public static final /* synthetic */ ts.h<Object>[] E0;
    public h A0;

    /* renamed from: v0, reason: collision with root package name */
    public r f36307v0;

    /* renamed from: w0, reason: collision with root package name */
    public hj.a f36308w0;

    /* renamed from: x0, reason: collision with root package name */
    public j f36309x0;

    /* renamed from: y0, reason: collision with root package name */
    public fn.a f36310y0;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final i f36311z0 = an.j.a(this);

    @NotNull
    public final xq.a B0 = new xq.a();

    @NotNull
    public String C0 = "message_box";

    /* compiled from: NotificationDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: NotificationDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<o1, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            g gVar = g.this;
            gVar.u0(false, false);
            hj.a.b(gVar.A0(), gVar.C0, "open_os_setting_screen", "modal_dialog", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
            j.t(gVar.C0(), gVar.C0, "open_push_notification_setting", "modal_dialog", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            if (gVar.B0().E.isChecked()) {
                hj.a.b(gVar.A0(), gVar.C0, "enabled_do_not_show_again", "modal_dialog", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                j.t(gVar.C0(), gVar.C0, "enabled_do_not_show_again", "modal_dialog", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                h hVar = gVar.A0;
                if (hVar != null) {
                    SharedPreferences sharedPreferences = hVar.f36320g;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putBoolean(hVar.f36318e, true).apply();
                    } else {
                        Intrinsics.k("sharedPreferences");
                        throw null;
                    }
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            fn.a aVar = gVar.f36310y0;
            if (aVar != null) {
                Intent intent = new Intent();
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.addFlags(268435456);
                Activity activity = aVar.f14016a;
                intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
                activity.startActivity(intent);
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: NotificationDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<o1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            g gVar = g.this;
            gVar.u0(false, false);
            hj.a.b(gVar.A0(), gVar.C0, "close_banner", "modal_dialog", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
            j.t(gVar.C0(), gVar.C0, "close_banner", "modal_dialog", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            h hVar = gVar.A0;
            if (hVar != null) {
                SharedPreferences sharedPreferences = hVar.f36320g;
                if (sharedPreferences != null) {
                    if (!sharedPreferences.getBoolean(hVar.f36318e, false)) {
                        h hVar2 = gVar.A0;
                        if (hVar2 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            SharedPreferences sharedPreferences2 = hVar2.f36320g;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().putLong(hVar2.f36317d, currentTimeMillis).apply();
                            } else {
                                Intrinsics.k("sharedPreferences");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                    if (gVar.B0().E.isChecked()) {
                        hj.a.b(gVar.A0(), gVar.C0, "enabled_do_not_show_again", "modal_dialog", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                        j.t(gVar.C0(), gVar.C0, "enabled_do_not_show_again", "modal_dialog", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                        h hVar3 = gVar.A0;
                        if (hVar3 != null) {
                            SharedPreferences sharedPreferences3 = hVar3.f36320g;
                            if (sharedPreferences3 != null) {
                                sharedPreferences3.edit().putBoolean(hVar3.f36318e, true).apply();
                            } else {
                                Intrinsics.k("sharedPreferences");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                    return Unit.f21786a;
                }
                Intrinsics.k("sharedPreferences");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    static {
        l lVar = new l(g.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/DialogEnablePushNotificationBinding;");
        z.f23717a.getClass();
        E0 = new ts.h[]{lVar};
        D0 = new a();
    }

    @NotNull
    public final hj.a A0() {
        hj.a aVar = this.f36308w0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("analyticsManager");
        throw null;
    }

    public final fj B0() {
        return (fj) this.f36311z0.a(this, E0[0]);
    }

    @NotNull
    public final j C0() {
        j jVar = this.f36309x0;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.k("firebaseAnalyticsManager");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007d, code lost:
    
        if (r1 != false) goto L29;
     */
    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(@NotNull Context context) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        h hVar = new h();
        this.A0 = hVar;
        Context applicationContext = g0();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "requireContext(...)");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(hVar.f36319f, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        hVar.f36320g = sharedPreferences;
        Context g0 = g0();
        Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
        if (!new h0.r(g0).a()) {
            h hVar2 = this.A0;
            if (hVar2 != null) {
                SharedPreferences sharedPreferences2 = hVar2.f36320g;
                if (sharedPreferences2 != null) {
                    long j10 = sharedPreferences2.getLong(hVar2.f36317d, -1L);
                    long currentTimeMillis = System.currentTimeMillis();
                    SharedPreferences sharedPreferences3 = hVar2.f36320g;
                    if (sharedPreferences3 != null) {
                        z10 = true;
                        if (!sharedPreferences3.getBoolean(hVar2.f36318e, false) && (j10 < 0 || currentTimeMillis - j10 >= TimeUnit.DAYS.toMillis(14L))) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    } else {
                        Intrinsics.k("sharedPreferences");
                        throw null;
                    }
                } else {
                    Intrinsics.k("sharedPreferences");
                    throw null;
                }
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
        z10 = false;
        if (!z10) {
            u0(false, false);
        } else {
            hj.a.b(A0(), this.C0, "display_banner", "modal_dialog", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
            j.t(C0(), this.C0, "display_banner", "modal_dialog", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void X() {
        Window window;
        super.X();
        Dialog dialog = this.f3505q0;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -2);
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        hr.l a10;
        hr.l a11;
        LayoutInflater from = LayoutInflater.from(g0());
        int i10 = fj.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        fj fjVar = (fj) v.Y(from, R.layout.dialog_enable_push_notification, null, false, null);
        Intrinsics.checkNotNullExpressionValue(fjVar, "inflate(...)");
        this.f36311z0.b(this, E0[0], fjVar);
        fj B0 = B0();
        h hVar = this.A0;
        if (hVar != null) {
            B0.n0(hVar);
            r rVar = this.f36307v0;
            if (rVar != null) {
                k a12 = rVar.a();
                xq.a aVar = this.B0;
                or.a.a(a12, aVar);
                h hVar2 = this.A0;
                if (hVar2 != null) {
                    r rVar2 = this.f36307v0;
                    if (rVar2 != null) {
                        a10 = p.a(hVar2.f36314a, rVar2, s.f1595a);
                        or.a.a(or.c.h(x.e(a10, "observeOn(...)"), null, null, new b(), 3), aVar);
                        h hVar3 = this.A0;
                        if (hVar3 != null) {
                            r rVar3 = this.f36307v0;
                            if (rVar3 != null) {
                                a11 = p.a(hVar3.f36315b, rVar3, s.f1595a);
                                or.a.a(or.c.h(x.e(a11, "observeOn(...)"), null, null, new c(), 3), aVar);
                                androidx.appcompat.app.b create = new b.a(g0()).setView(B0().f15082e).create();
                                Intrinsics.checkNotNullExpressionValue(create, "create(...)");
                                return create;
                            }
                            Intrinsics.k("doubleClickPreventer");
                            throw null;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    Intrinsics.k("doubleClickPreventer");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("doubleClickPreventer");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
