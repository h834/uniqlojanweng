package dp;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import androidx.core.content.FileProvider;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseWebFragment.kt */
/* loaded from: classes2.dex */
public final class q extends g.a<Unit, String> {

    /* renamed from: a, reason: collision with root package name */
    public File f12239a;

    @Override // g.a
    public final Object c(Intent intent, int i10) {
        String str;
        if (i10 == -1) {
            File file = this.f12239a;
            if (file != null) {
                str = file.toString();
                this.f12239a = null;
                return str;
            }
        } else {
            File file2 = this.f12239a;
            if (file2 != null) {
                file2.delete();
            }
        }
        str = null;
        this.f12239a = null;
        return str;
    }

    @Override // g.a
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Intent a(@NotNull Context context, @NotNull Unit input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        String format = new SimpleDateFormat("yyyyMMdd_HHmmss", lj.i.b(context)).format(new Date());
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        File createTempFile = File.createTempFile(format + "_", ".jpg", context.getExternalFilesDir(Environment.DIRECTORY_PICTURES));
        this.f12239a = createTempFile;
        createTempFile.createNewFile();
        Uri b9 = FileProvider.a(context, "com.uniqlo.sg.catalogue.fileprovider").b(createTempFile);
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", b9);
        return intent;
    }
}
