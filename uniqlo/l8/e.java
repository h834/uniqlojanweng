package l8;

import aj.t;
import com.fastretailing.data.navigation.entity.CmsResultEr;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import jh.h;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationReaderLocalImpl.kt */
/* loaded from: classes.dex */
public final class e implements d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final File f22346a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f22347b;

    public e(@NotNull File navigationFile, @NotNull h gson) {
        Intrinsics.checkNotNullParameter(navigationFile, "navigationFile");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.f22346a = navigationFile;
        this.f22347b = gson;
    }

    @Override // l8.d
    public final boolean a() {
        return this.f22346a.exists();
    }

    @Override // l8.d
    @NotNull
    public final CmsResultEr b() {
        FileReader fileReader = new FileReader(this.f22346a);
        try {
            Object b9 = this.f22347b.b(fileReader, CmsResultEr.class);
            Intrinsics.checkNotNullExpressionValue(b9, "fromJson(...)");
            CmsResultEr cmsResultEr = (CmsResultEr) b9;
            t.F(fileReader, null);
            return cmsResultEr;
        } finally {
        }
    }

    @Override // l8.d
    public final boolean c(@NotNull CmsResultEr cmsResultEr) {
        Intrinsics.checkNotNullParameter(cmsResultEr, "cmsResultEr");
        try {
            FileWriter fileWriter = new FileWriter(this.f22346a, false);
            try {
                this.f22347b.k(cmsResultEr, fileWriter);
                Unit unit = Unit.f21786a;
                t.F(fileWriter, null);
                return true;
            } finally {
            }
        } catch (IOException unused) {
            return false;
        }
    }
}
