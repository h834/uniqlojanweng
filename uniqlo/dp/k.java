package dp;

import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import dp.b;
import java.io.File;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseWebFragment.kt */
/* loaded from: classes2.dex */
public final class k extends g.a<Unit, String> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function0<Boolean> f12223a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final g.b f12224b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final p f12225c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final q f12226d;

    public k(@NotNull b.f hasCameraPermission) {
        Intrinsics.checkNotNullParameter(hasCameraPermission, "hasCameraPermission");
        this.f12223a = hasCameraPermission;
        this.f12224b = new g.b();
        this.f12225c = new p();
        this.f12226d = new q();
    }

    @Override // g.a
    public final Intent a(androidx.activity.k context, Object obj) {
        boolean z10;
        boolean z11;
        Intent intent;
        Unit input = (Unit) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent2 = new Intent("android.intent.action.PICK");
        intent2.setType("image/*");
        if (intent2.resolveActivity(context.getPackageManager()) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        if (new Intent("android.media.action.IMAGE_CAPTURE").resolveActivity(context.getPackageManager()) != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        Intent a10 = this.f12224b.a(context, "image/*");
        Intent intent3 = null;
        if (z10) {
            Unit input2 = Unit.f21786a;
            this.f12225c.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(input2, "input");
            intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
        } else {
            intent = null;
        }
        if (z11 && this.f12223a.invoke().booleanValue()) {
            intent3 = this.f12226d.a(context, Unit.f21786a);
        }
        Intent createChooser = Intent.createChooser(a10, "");
        Intent[] elements = {intent, intent3};
        Intrinsics.checkNotNullParameter(elements, "elements");
        ArrayList h = zr.m.h(elements);
        if (!h.isEmpty()) {
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) h.toArray(new Intent[0]));
        }
        Intrinsics.checkNotNullExpressionValue(createChooser, "apply(...)");
        return createChooser;
    }

    @Override // g.a
    public final Object c(Intent intent, int i10) {
        String str;
        boolean z10;
        Intent intent2;
        Uri uri;
        Uri data;
        q qVar = this.f12226d;
        if (i10 == -1) {
            this.f12224b.getClass();
            if (i10 == -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                intent2 = intent;
            } else {
                intent2 = null;
            }
            if (intent2 != null) {
                uri = intent2.getData();
            } else {
                uri = null;
            }
            if (uri == null || (str = uri.toString()) == null) {
                this.f12225c.getClass();
                if (i10 == -1 && intent != null && (data = intent.getData()) != null) {
                    str = data.toString();
                } else {
                    str = null;
                }
                if (str == null) {
                    if (i10 == -1) {
                        File file = qVar.f12239a;
                        if (file != null) {
                            str = file.toString();
                            qVar.f12239a = null;
                        }
                    } else {
                        File file2 = qVar.f12239a;
                        if (file2 != null) {
                            file2.delete();
                        }
                    }
                    str = null;
                    qVar.f12239a = null;
                }
            }
        } else {
            str = null;
        }
        File file3 = qVar.f12239a;
        if (file3 != null && file3.length() == 0) {
            file3.delete();
        }
        qVar.f12239a = null;
        return str;
    }
}
