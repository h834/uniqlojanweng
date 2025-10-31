package xm;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.b;
import com.uniqlo.sg.catalogue.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p9.j0;

/* compiled from: CameraConfirmationDialogFragment.kt */
/* loaded from: classes2.dex */
public final class a extends androidx.fragment.app.n {

    /* renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ int f36226x0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f36227v0;

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f36228w0;

    public a(@NotNull dp.g openAppSetting, @NotNull dp.h startImageChooser) {
        Intrinsics.checkNotNullParameter(openAppSetting, "openAppSetting");
        Intrinsics.checkNotNullParameter(startImageChooser, "startImageChooser");
        this.f36227v0 = openAppSetting;
        this.f36228w0 = startImageChooser;
    }

    @Override // androidx.fragment.app.n, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.f36228w0.invoke();
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        b.a aVar = new b.a(g0(), R.style.CustomDialog);
        aVar.b(R.string.text_camera);
        aVar.a(R.string.text_prohibited_camera_access);
        androidx.appcompat.app.b create = aVar.setPositiveButton(R.string.text_ok, new o9.c(this, 1)).setNegativeButton(R.string.text_cancel, new j0(this, 1)).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        return create;
    }
}
