package me.rerere.matrix._;

import java.util.ArrayList;
import java.util.Vector;

public class aq implements a2 {
   private long a;
   private int[] b;
   private a2 c;
   private long d;
   private long[] j;
   private static long[] k = new long[64];
   static int[] e;
   private static ArrayList f;
   private static Vector m;
   private static int i;
   private static Object o;
   private static int h = 52;
   private static int l = 128;
   private static int n = 17;

   public static Object g() {
      return o;
   }

   public static a2 a(long var0, long var2, Object var4) {
      ax.a(var0 > 0L);
      a2 var5 = d(var0);
      a2 var6 = d(var2);
      a2 var7 = ax.a(var5, var6);
      if (var4 != null) {
         m.add(var4);
      }

      return var7;
   }

   static a2 c(long var0) {
      int var2 = (int)a(var0, h, 63, e, k);
      if (var2 < i) {
         return (a2)f.get(var2);
      }

      if (f.size() % l == 0) {
         e = (int[])e.clone();
      }

      aq var3 = new aq(var0);
      f.add(var3);
      return var3;
   }

   private static a2 d(long var0) {
      return new aq(var0);
   }

   static void a(ax var0) {
      i = f.size();
      c();
      var0.d();
   }

   static void b(ax var0) {
      c();
      int[] var10000 = e = new int[64];
      var10000[0] = -49;
      var10000[1] = -20;
      var10000[2] = -4;
      var10000[3] = -29;
      var10000[4] = -24;
      var10000[5] = -38;
      var10000[6] = 4;
      var10000[7] = -20;
      var10000[8] = -34;
      var10000[9] = -1;
      var10000[10] = 1;
      var10000[11] = -3;
      var10000[12] = -36;
      var10000[13] = -25;
      var10000[14] = 3;
      var10000[15] = -31;
      var10000[16] = -39;
      var10000[17] = -1;
      var10000[18] = 1;
      var10000[19] = -20;
      var10000[20] = -11;
      var10000[21] = 20;
      var10000[22] = -3;
      var10000[23] = -35;
      var10000[24] = -39;
      var10000[25] = 3;
      var10000[26] = -21;
      var10000[27] = 20;
      var10000[28] = 24;
      var10000[29] = -1;
      var10000[30] = 1;
      var10000[31] = 11;
      var10000[32] = 29;
      var10000[33] = -28;
      var10000[34] = -16;
      var10000[35] = -25;
      var10000[36] = -17;
      var10000[37] = -8;
      var10000[38] = 25;
      var10000[39] = 20;
      var10000[40] = -1;
      var10000[41] = 1;
      var10000[42] = 34;
      var10000[43] = 38;
      var10000[44] = -13;
      var10000[45] = 8;
      var10000[46] = 31;
      var10000[47] = 21;
      var10000[48] = 36;
      var10000[49] = 49;
      var10000[50] = 16;
      var10000[51] = -1;
      var10000[52] = 1;
      var10000[53] = 17;
      var10000[54] = -5;
      var10000[55] = 39;
      var10000[56] = -6;
      var10000[57] = 13;
      var10000[58] = 35;
      var10000[59] = 5;
      var10000[60] = 25;
      var10000[61] = 28;
      var10000[62] = 6;
      var10000[63] = 39;
      var0.c();
   }

   private aq(long var1) {
      this.a = var1;
      this.b = e;
      this.j = k;
   }

   @Override
   public long a(long var1) {
      long var3 = this.a(8, 55);
      long var5 = this.a ^ var1 ^ this.d;
      this.a = var5;
      if (this.c != null) {
         this.c.a(var1);
      }

      return var3;
   }

   @Override
   public void b(long var1) {
      this.d = var1;
   }

   @Override
   public void a(a2 var1) {
      if (this != var1) {
         if (this.c == null) {
            this.c = var1;
         } else {
            this.c.a(var1);
         }
      }
   }

   @Override
   public int hashCode() {
      return (int)this.a(8);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 instanceof aq ? this.a(56) == ((aq)var1).a(56) : false;
      }
   }

   @Override
   public boolean b(a2 var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 instanceof aq ? this.a(56, 63) - ((aq)var1).a(56, 63) <= 0L : true;
      }
   }

   @Override
   public int[] b() {
      return this.b;
   }

   private long a(int var1) {
      return this.a(0, var1 - 1);
   }

   private long a(int var1, int var2) {
      return a(this.a, var1, var2, this.b, this.j);
   }

   private static long a(long var0, int var2, int var3, int[] var4, long[] var5) {
      long var6 = 0L;
      int var8 = var4.length;

      for (int var9 = 0; var9 < var8; var9++) {
         long var10 = var0 & k[var9];
         long var12 = (long)var4[var9];
         if (var10 != 0L) {
            if (var12 > 0) {
               var10 >>>= var12;
            } else if (var12 < 0) {
               var10 <<= ~var12 + 1;
            }

            var6 |= var10;
         }
      }

      byte var13 = 64;
      long var14 = var6;
      long var11 = (long)(var13 - 1 - var3);
      if (var11 > 0) {
         var14 <<= var11;
      }

      long var15 = (long)(var2 + var13 - 1 - var3);
      if (var15 > 0) {
         var14 >>>= var15;
      }

      return var14;
   }

   private static void c() {
      byte var0 = 0;
      a(0, f.size() - 1, f, new ArrayList(f), var0);
   }

   private static void a(int var0, int var1, ArrayList var2, ArrayList var3, int var4) {
      if (var0 < var1) {
         int var5 = var0 + (var1 - var0) / 2;
         if (++var4 < n) {
            a(var0, var5, var2, var3, var4);
            a(var5 + 1, var1, var2, var3, var4);
         }

         a(var0, var5, var1, var2, var3);
      }
   }

   private static void a(int var0, int var1, int var2, ArrayList var3, ArrayList var4) {
      int var5 = var0;
      int var6 = var1 + 1;

      for (int var7 = var0; var7 <= var2; var7++) {
         var4.set(var7, var3.get(var7));
      }

      while (var5 <= var1 && var6 <= var2) {
         a2 var8;
         if (((a2)var4.get(var5)).b((a2)var4.get(var6))) {
            var8 = (a2)var4.get(var5++);
         } else {
            var8 = (a2)var4.get(var6++);
         }

         var3.set(var0, var8);
         var0++;
      }

      while (var5 <= var1) {
         var3.set(var0, var4.get(var5));
         var0++;
         var5++;
      }
   }

   static {
      long var0 = 1L;

      for (int var2 = 0; var2 < 64; var2++) {
         k[var2] = var0;
         var0 <<= 1;
      }

      o = new Object();
      m = new Vector();
      f = new ArrayList();
      a0();
      i = f.size();
      c();
   }

   private static void a0() {
      e = new int[]{
         -55,
         -13,
         -9,
         -55,
         -16,
         -54,
         -45,
         -37,
         -37,
         -9,
         -31,
         9,
         -22,
         -20,
         13,
         -33,
         -23,
         -30,
         9,
         -30,
         16,
         -36,
         -5,
         -17,
         -7,
         -1,
         1,
         5,
         -33,
         -6,
         -16,
         7,
         -4,
         20,
         22,
         6,
         4,
         -13,
         -25,
         23,
         17,
         31,
         -1,
         1,
         37,
         37,
         16,
         30,
         33,
         30,
         13,
         45,
         -10,
         -7,
         -2,
         55,
         2,
         36,
         55,
         54,
         7,
         33,
         10,
         25
      };
      f.add(new aq(-4805922771566988536L));
      f.add(new aq(-8113046349822628080L));
      f.add(new aq(4494450963589414234L));
      f.add(new aq(2135593382114514754L));
      f.add(new aq(-800631235748005382L));
      f.add(new aq(-2911372195554864462L));
      f.add(new aq(2711736436636720474L));
      f.add(new aq(-8960768309762223988L));
      f.add(new aq(-2767417428579109922L));
      f.add(new aq(3969894027417230942L));
      f.add(new aq(4647189813366045246L));
      f.add(new aq(-2868732366228353774L));
      f.add(new aq(4534612826620408364L));
      f.add(new aq(6893781978039814172L));
      f.add(new aq(-1897335899897447938L));
      f.add(new aq(331623030628915944L));
      f.add(new aq(3812922208013339086L));
      f.add(new aq(4552881793124018450L));
      f.add(new aq(-15381320527261258L));
      f.add(new aq(1343489110237470150L));
      f.add(new aq(-4426482029234853086L));
      f.add(new aq(8559232169529988834L));
      f.add(new aq(267456009167060470L));
      f.add(new aq(-2911372195552767342L));
      f.add(new aq(2424240800792107910L));
      f.add(new aq(-7038017875187937904L));
      f.add(new aq(-7800772616998370352L));
      f.add(new aq(5704334691447794284L));
      f.add(new aq(-2250370141798528764L));
      f.add(new aq(2596342015557585724L));
      f.add(new aq(5049701169778228270L));
      f.add(new aq(-8235654236006741492L));
      f.add(new aq(749379674074803482L));
      f.add(new aq(4750266149296445576L));
      f.add(new aq(1604333234534695838L));
      f.add(new aq(-8788740009022339242L));
      f.add(new aq(8134602149599265112L));
      f.add(new aq(1775190777813529182L));
      f.add(new aq(-2505695042989324400L));
      f.add(new aq(-4125639143668006298L));
      f.add(new aq(8293244590749230180L));
      f.add(new aq(9061784905248627264L));
      f.add(new aq(7381469610005161600L));
      f.add(new aq(-42704932650457106L));
      f.add(new aq(-585002515171057420L));
      f.add(new aq(-5004375554674117624L));
      f.add(new aq(1251275249511110370L));
      f.add(new aq(-5433576729964541434L));
      f.add(new aq(-2508097762182933056L));
      f.add(new aq(4040274153742738530L));
      f.add(new aq(2085682005346587744L));
      f.add(new aq(7862319345635387630L));
      f.add(new aq(-5906613875511704038L));
      f.add(new aq(3440229575000481422L));
      f.add(new aq(5553969462536118518L));
      f.add(new aq(-7386897370442765724L));
      f.add(new aq(1739765571676484958L));
      f.add(new aq(-5835182847396575848L));
      f.add(new aq(2103838298959890262L));
      f.add(new aq(8879208991993139714L));
      f.add(new aq(4323640889407680264L));
      f.add(new aq(-1687818377526001472L));
      f.add(new aq(7626590461415995438L));
      f.add(new aq(936171370558140164L));
      f.add(new aq(-1677864782062573530L));
      f.add(new aq(-3443148565155065578L));
      f.add(new aq(-5085999216125616388L));
      f.add(new aq(-5706716603505862918L));
      f.add(new aq(4014530114586643304L));
      f.add(new aq(-1804436172023056218L));
      f.add(new aq(-3925255782777025026L));
      f.add(new aq(4222318515209469524L));
      f.add(new aq(-2349996097875118074L));
      f.add(new aq(-8293109159174283192L));
      f.add(new aq(-1142061591660072626L));
      f.add(new aq(-381805653665345098L));
      f.add(new aq(-7879014491361640046L));
      f.add(new aq(-5732659363462838448L));
      f.add(new aq(3868767206807825256L));
      f.add(new aq(-8689115364215902768L));
      f.add(new aq(3006435318541172356L));
      f.add(new aq(6710707943595143656L));
      f.add(new aq(-5662982476759180514L));
      f.add(new aq(6637492461885616996L));
      f.add(new aq(8166285932901253962L));
      f.add(new aq(-1881180814747346890L));
      f.add(new aq(-2736006977032486764L));
      f.add(new aq(5227636505781466850L));
      f.add(new aq(-1325222965789936922L));
      f.add(new aq(3618531625001793722L));
      f.add(new aq(-5134213646543825166L));
      f.add(new aq(5981165626081873434L));
      f.add(new aq(-7053614135587282248L));
      f.add(new aq(-3463161884625394436L));
      f.add(new aq(-609471731539951884L));
      f.add(new aq(3696317669103385266L));
      f.add(new aq(1475348916226705126L));
      f.add(new aq(1466341991849871078L));
      f.add(new aq(3651339373199293128L));
      f.add(new aq(-8938576504311760374L));
      f.add(new aq(-5812237676704506196L));
      f.add(new aq(-4769634181325704592L));
      f.add(new aq(3776936266306067554L));
      f.add(new aq(-2494586963302918688L));
      f.add(new aq(-1511707513858569260L));
      f.add(new aq(-3097174855732032924L));
      f.add(new aq(6370080441958238214L));
      f.add(new aq(-5492865654899139720L));
      f.add(new aq(1558890827199266372L));
      f.add(new aq(-537837161917115306L));
      f.add(new aq(6196365022540653830L));
      f.add(new aq(-8920412278963452698L));
      f.add(new aq(-133138764262737552L));
      f.add(new aq(-2065868068821190174L));
      f.add(new aq(-4149412107334661588L));
      f.add(new aq(-4051958986578464432L));
      f.add(new aq(-5361834481349993630L));
      f.add(new aq(912754645586274042L));
      f.add(new aq(-4129547403338420128L));
      f.add(new aq(916288989212466996L));
      f.add(new aq(-8064714874702392988L));
      f.add(new aq(8999258115237193666L));
      f.add(new aq(-1741202257374911688L));
      f.add(new aq(5122853610992203126L));
      f.add(new aq(-858391242792948680L));
      f.add(new aq(9219267962499783896L));
      f.add(new aq(4099867395411855186L));
      f.add(new aq(-552093468806247654L));
      f.add(new aq(-7791997584182050864L));
      f.add(new aq(4543874318722935066L));
      f.add(new aq(2817534256950065708L));
      f.add(new aq(5779120439184250640L));
      f.add(new aq(-5850492915603117714L));
      f.add(new aq(5528684908224240154L));
      f.add(new aq(-7658950797926309126L));
      f.add(new aq(-7094357864427748886L));
      f.add(new aq(-897853362161252550L));
      f.add(new aq(3269862347181045496L));
      f.add(new aq(7800515241656790956L));
      f.add(new aq(-7370841119768094210L));
      f.add(new aq(-7249274556331502534L));
      f.add(new aq(-3960793260556425956L));
      f.add(new aq(-5684535831371142452L));
      f.add(new aq(-8920412278963452730L));
      f.add(new aq(3214969538531892686L));
      f.add(new aq(6845499066371914322L));
      f.add(new aq(8304067823308733344L));
      f.add(new aq(7847756446019527860L));
      f.add(new aq(7306595728131155308L));
      f.add(new aq(-1018005733137472184L));
      f.add(new aq(-1475560137676606926L));
      f.add(new aq(5631131411326851918L));
      f.add(new aq(-2099114971107442932L));
      e = (int[])e.clone();
      f.add(new aq(8590464830216609926L));
      f.add(new aq(-2585218740157112504L));
      f.add(new aq(-3611161350019551062L));
      f.add(new aq(3622378711383128220L));
      f.add(new aq(-2752504971999660010L));
      f.add(new aq(-1385654774640111498L));
      f.add(new aq(-3886065920786340702L));
      f.add(new aq(-2827121965142163084L));
      f.add(new aq(-2221725500155176236L));
      f.add(new aq(8471999374861800498L));
      f.add(new aq(5939191773551861666L));
      f.add(new aq(-2942052549839840570L));
      f.add(new aq(-2007479953280869934L));
      f.add(new aq(-137981666238056478L));
      f.add(new aq(21322244294051514L));
      f.add(new aq(-7974392125188097060L));
      f.add(new aq(3787069604103308472L));
      f.add(new aq(-336715031115977320L));
      f.add(new aq(-2577064667931106566L));
      f.add(new aq(419233446251359692L));
      f.add(new aq(4708421946387124870L));
      f.add(new aq(-4949762883682370600L));
      f.add(new aq(1360387534973727910L));
      f.add(new aq(-7986319148180881138L));
      f.add(new aq(3200030089555920428L));
      f.add(new aq(-5727116296123134274L));
      f.add(new aq(-8597538379424389136L));
      f.add(new aq(-2893053789216056264L));
      f.add(new aq(6474330180464690392L));
      f.add(new aq(2517544349521266458L));
      f.add(new aq(2573882474978879756L));
      f.add(new aq(3526689885340458616L));
      f.add(new aq(2861556930563246046L));
      f.add(new aq(-3874621617050594198L));
      f.add(new aq(-6115558744356264886L));
      f.add(new aq(-6908520482590467534L));
      f.add(new aq(-3039097623614084630L));
      f.add(new aq(-6123055899192111926L));
      f.add(new aq(4801301230647991980L));
      f.add(new aq(2231845165854656102L));
      f.add(new aq(6689295065262446470L));
      f.add(new aq(-5306013276639912188L));
      f.add(new aq(-3092671530982569396L));
      f.add(new aq(-1627271755060954476L));
      f.add(new aq(-5333677999215690478L));
      f.add(new aq(-3372786826831304164L));
      f.add(new aq(-6003689424081498222L));
      f.add(new aq(3549795689578975866L));
      f.add(new aq(2455998000553909484L));
      f.add(new aq(-3355535364181267116L));
      f.add(new aq(-8381138173667338242L));
      f.add(new aq(-2024304011583553704L));
      f.add(new aq(-2020125107588601802L));
      f.add(new aq(-2170575111982290078L));
      f.add(new aq(997775766946089626L));
      f.add(new aq(2392780626517497046L));
      f.add(new aq(8898548309424028166L));
      f.add(new aq(2483307272986855496L));
      f.add(new aq(1718284448234283916L));
      f.add(new aq(1386296094660467152L));
      f.add(new aq(-8206055940190282452L));
      f.add(new aq(-7866115615033665868L));
      f.add(new aq(-4004795912686534762L));
      f.add(new aq(-753279479241948620L));
      f.add(new aq(-3916451963129531022L));
      f.add(new aq(7880014243025023870L));
      f.add(new aq(7918844437657128642L));
      f.add(new aq(-7804296869460392438L));
      f.add(new aq(-6296656190103027710L));
      f.add(new aq(8073446691394277282L));
      f.add(new aq(-7757739746961693468L));
      f.add(new aq(7189005123056282142L));
      f.add(new aq(113756176259326776L));
      f.add(new aq(4736062352111045234L));
      f.add(new aq(-3624547505096472158L));
      f.add(new aq(5473884757356111886L));
      f.add(new aq(7353676555734937322L));
      f.add(new aq(-8879062458916168180L));
      f.add(new aq(-3470948918958863880L));
      f.add(new aq(2057552902607709270L));
      f.add(new aq(3211869188461933648L));
      f.add(new aq(-8790449671011678892L));
      f.add(new aq(7256307590626061950L));
      f.add(new aq(-731432250101143894L));
      f.add(new aq(-1812070447031588182L));
      f.add(new aq(1619811703005614168L));
      f.add(new aq(5137343175297559326L));
      f.add(new aq(8871526986269276686L));
      f.add(new aq(4646914274281359850L));
      f.add(new aq(-8001301149793598330L));
      f.add(new aq(-4535858638057110094L));
      f.add(new aq(402657050311648558L));
      f.add(new aq(-8515405832071111276L));
      f.add(new aq(-8537579730480636064L));
      f.add(new aq(5604619888452785430L));
      f.add(new aq(1065331999697333326L));
      f.add(new aq(5338777510080688186L));
      f.add(new aq(1933978659269666314L));
      f.add(new aq(4178538336614310930L));
      f.add(new aq(-8346046279066818064L));
      f.add(new aq(3604634689247297998L));
      f.add(new aq(8645524872978888666L));
      f.add(new aq(-6207348874574201168L));
      f.add(new aq(2826873279185151412L));
      f.add(new aq(-640296645736471180L));
      f.add(new aq(4257572289944838872L));
      f.add(new aq(8048011313226037426L));
      f.add(new aq(8805326666205263572L));
      f.add(new aq(5890414099105247748L));
      f.add(new aq(1854983660937728334L));
      f.add(new aq(-3536730444541826244L));
      f.add(new aq(935727327014686528L));
      f.add(new aq(4609680385906939318L));
      f.add(new aq(-7968441573957852740L));
      f.add(new aq(3898070829055090044L));
      f.add(new aq(-5382276699466293242L));
      f.add(new aq(-4335236248269429716L));
      f.add(new aq(8191916159377138874L));
      f.add(new aq(5990499723742079212L));
      f.add(new aq(1881014440154136386L));
      f.add(new aq(1178592661166508700L));
      f.add(new aq(-517630204022018608L));
      f.add(new aq(879250988062742380L));
      f.add(new aq(-4790193554701034256L));
      f.add(new aq(4571493765818802754L));
      f.add(new aq(-1254425620565867470L));
      f.add(new aq(-8372050857277850568L));
      f.add(new aq(-6059306885835065262L));
      f.add(new aq(1195396474173555898L));
      f.add(new aq(5755731782199518636L));
      f.add(new aq(-5567509104255630110L));
      f.add(new aq(7042429159029816196L));
      f.add(new aq(-4095348959556003524L));
      f.add(new aq(-1667756967152974672L));
      f.add(new aq(1975087956949439134L));
      f.add(new aq(-5054756259354245236L));
      f.add(new aq(-4460378925658782642L));
      f.add(new aq(7821482878105580808L));
      f.add(new aq(6120335584070237110L));
      f.add(new aq(-8156762661509265182L));
      f.add(new aq(5938066625262036524L));
      f.add(new aq(3086577013118492360L));
      f.add(new aq(605243779096752080L));
      f.add(new aq(2984089228214508868L));
      f.add(new aq(4989835845878824482L));
      f.add(new aq(2478509559521666760L));
      f.add(new aq(503659418926002952L));
      f.add(new aq(-262951074249424472L));
      f.add(new aq(1758573848625844660L));
      f.add(new aq(-2612430295726013072L));
      f.add(new aq(3112569746802173242L));
      f.add(new aq(-6955931758139234034L));
      f.add(new aq(2605363707747228394L));
      f.add(new aq(-1829699082776260854L));
      f.add(new aq(4278897683895097998L));
      f.add(new aq(-6203235061288641706L));
      f.add(new aq(-5138585381076505030L));
      f.add(new aq(583958270887780534L));
      f.add(new aq(243539986946110542L));
      f.add(new aq(2297604739660012232L));
      f.add(new aq(4477568866482579032L));
      f.add(new aq(8126546086311458394L));
      f.add(new aq(-1548414483458545770L));
      f.add(new aq(5718961528697100648L));
      f.add(new aq(8352757006144880260L));
      f.add(new aq(109074978721684284L));
      f.add(new aq(-2620094195937289566L));
      f.add(new aq(-9186550485737970044L));
      f.add(new aq(6113466640998896420L));
      f.add(new aq(-4477159059604127286L));
      f.add(new aq(-2588689329238787708L));
      f.add(new aq(2390375694306336882L));
      f.add(new aq(-5122797733503486224L));
      f.add(new aq(-6304305074919288372L));
      f.add(new aq(8462985077675236230L));
      f.add(new aq(6576126936262987778L));
      f.add(new aq(-7147369729544154176L));
      f.add(new aq(678513683445558322L));
      f.add(new aq(2396332397124243440L));
      f.add(new aq(1019515338404881034L));
      f.add(new aq(-3063511993566374216L));
      f.add(new aq(-7260054202848012304L));
      f.add(new aq(6039957902231682326L));
      f.add(new aq(-6634119684313660262L));
      f.add(new aq(-2793855021206022450L));
      f.add(new aq(3949736524072307318L));
      f.add(new aq(5642670404002537092L));
      f.add(new aq(-4934841401074208262L));
      f.add(new aq(-4449652352524195790L));
      f.add(new aq(-8473852140707338196L));
      f.add(new aq(4086248354426340858L));
      f.add(new aq(-2221725774764647716L));
      f.add(new aq(1712715394856059062L));
      f.add(new aq(109893097715370600L));
      f.add(new aq(7333158306215425634L));
      f.add(new aq(5107322107181557810L));
      f.add(new aq(-4161340383804895054L));
      f.add(new aq(6574611762381850242L));
      f.add(new aq(2945513013428510138L));
      f.add(new aq(-7704516402216891708L));
      f.add(new aq(9127111430051872152L));
      f.add(new aq(-7924737997446394668L));
      e = (int[])e.clone();
      f.add(new aq(7480639293548660622L));
      f.add(new aq(-8578693177244528094L));
      f.add(new aq(-8823440883211588208L));
      f.add(new aq(-8323405775049684288L));
      f.add(new aq(-8894283974870199214L));
      f.add(new aq(4775592940243487176L));
      f.add(new aq(3025311891417157040L));
      f.add(new aq(3533383393062858340L));
      f.add(new aq(7457517926868242858L));
      f.add(new aq(-7387609657648787544L));
      f.add(new aq(364193088226339632L));
      f.add(new aq(-2269576459938713996L));
      f.add(new aq(8070565231166018500L));
      f.add(new aq(-8411378590503241800L));
      f.add(new aq(4049764135894538386L));
      f.add(new aq(5488091119872782588L));
      f.add(new aq(7646914319493978862L));
      f.add(new aq(7360298793664854712L));
      f.add(new aq(1424600811241725758L));
      f.add(new aq(6844396148819786382L));
      f.add(new aq(4676894976831125434L));
      f.add(new aq(6309430315030945664L));
      f.add(new aq(-4111801067746070720L));
      f.add(new aq(5627703244625725606L));
      f.add(new aq(-6669202741082344392L));
      f.add(new aq(-208991227510811922L));
      f.add(new aq(6953265239110904724L));
      f.add(new aq(-2604495371247259672L));
      f.add(new aq(2285640139076970660L));
      f.add(new aq(7589443422804048380L));
      f.add(new aq(7121466868771682168L));
      f.add(new aq(-1976788578909885192L));
      f.add(new aq(2724778810634670638L));
      f.add(new aq(2354582136846580530L));
      f.add(new aq(-2532292307800278898L));
      f.add(new aq(-63607815887446620L));
      f.add(new aq(-5984149345485183106L));
      f.add(new aq(-1479537972617068626L));
      f.add(new aq(3169852323478865422L));
      f.add(new aq(-5642365375316971606L));
      f.add(new aq(1565564914506748496L));
      f.add(new aq(-1653939976191583984L));
      f.add(new aq(-5170226098657615878L));
      f.add(new aq(-1333569549709422610L));
      f.add(new aq(-2789602097822105564L));
      f.add(new aq(3704949978643668398L));
      f.add(new aq(-1347668502635003950L));
      f.add(new aq(8766603480166530680L));
      f.add(new aq(-8446135564883435792L));
      f.add(new aq(6129783143443102584L));
      f.add(new aq(410658339959151452L));
      f.add(new aq(-4866435416266515270L));
      f.add(new aq(7972718555150045438L));
      f.add(new aq(-1901453169361678122L));
      f.add(new aq(5750307458877513354L));
      f.add(new aq(-1854920763689756542L));
      f.add(new aq(-3580327074016916874L));
      f.add(new aq(-8302116083551117240L));
      f.add(new aq(7426146179504525282L));
      f.add(new aq(-1568131574030884934L));
      f.add(new aq(-6457469911865921244L));
      f.add(new aq(-7586192768557065070L));
      f.add(new aq(-3534743139295980698L));
      f.add(new aq(-946387190832533202L));
      f.add(new aq(4888910922352464424L));
      f.add(new aq(-1606178118233817906L));
      f.add(new aq(-3168676790425225258L));
      f.add(new aq(-4343431815934782124L));
      f.add(new aq(2854437416656258828L));
      f.add(new aq(3536678884439933252L));
      f.add(new aq(2859529213321688392L));
      f.add(new aq(-2232030426519338266L));
      f.add(new aq(5624796509548168810L));
      f.add(new aq(-2244768654045083754L));
      f.add(new aq(4382517862300311218L));
      f.add(new aq(-2443901766246001102L));
      f.add(new aq(-2982070266387603396L));
      f.add(new aq(7964370692361145644L));
      f.add(new aq(-7627289910653728744L));
      f.add(new aq(-3259616955454675480L));
      f.add(new aq(-817888322637644826L));
      f.add(new aq(706620457771550620L));
      f.add(new aq(-628138187361182540L));
      f.add(new aq(6163474275072177184L));
      f.add(new aq(8903783504344065660L));
      f.add(new aq(7610216679634595756L));
      f.add(new aq(-5392112910969010944L));
      f.add(new aq(5315670716647536404L));
      f.add(new aq(2980329121423148096L));
      f.add(new aq(3879905473418740820L));
      f.add(new aq(-8360402364405649570L));
      f.add(new aq(293232992566113536L));
      f.add(new aq(5062525911227311672L));
      f.add(new aq(6902206305470418912L));
      f.add(new aq(-737823940615963160L));
      f.add(new aq(2023352790315027728L));
      f.add(new aq(-6956193075418695392L));
      f.add(new aq(4420871779429511326L));
      f.add(new aq(-8193335912969016278L));
      f.add(new aq(-8385162150803846014L));
      f.add(new aq(2773859736683061264L));
      f.add(new aq(2485096778716357012L));
      f.add(new aq(-1515160074046948816L));
      f.add(new aq(-8330430600371533702L));
      f.add(new aq(-7283178277881445070L));
      f.add(new aq(-4933283049452336996L));
      f.add(new aq(5320725064637989044L));
      f.add(new aq(-3364530803854312528L));
      f.add(new aq(-4029496373285357142L));
      f.add(new aq(-4471052900866567558L));
      f.add(new aq(-8227039960592489618L));
      f.add(new aq(-2947823050708446336L));
      f.add(new aq(3495328970061236008L));
      f.add(new aq(8833685417284723696L));
      f.add(new aq(6491062629025311728L));
      f.add(new aq(-8219687591261839208L));
      f.add(new aq(7160518624930659122L));
      f.add(new aq(295274810483993220L));
      f.add(new aq(-5750900877335753698L));
      f.add(new aq(6380092808063127308L));
      f.add(new aq(7518167431610909688L));
      f.add(new aq(9211023525760496616L));
      f.add(new aq(-6366462017707118160L));
      f.add(new aq(-6982312521058339172L));
      f.add(new aq(2510276346981551156L));
      f.add(new aq(4950645615410558182L));
      f.add(new aq(6164400937095064410L));
      f.add(new aq(-7486165373728863470L));
      f.add(new aq(-8385561381550490576L));
      f.add(new aq(7743863554692862172L));
      f.add(new aq(3313501892907967272L));
      f.add(new aq(-1037768356307079710L));
      f.add(new aq(4029317440763117124L));
      f.add(new aq(-8392154961246053058L));
      f.add(new aq(-8013256342394313798L));
      f.add(new aq(-1243384945861769056L));
      f.add(new aq(-4812645855637376608L));
      f.add(new aq(6948478749049200650L));
      f.add(new aq(8088842318528624716L));
      f.add(new aq(8862669690707677012L));
      f.add(new aq(8160407708583399956L));
      f.add(new aq(3138647404666280076L));
      f.add(new aq(-561742255311080588L));
      f.add(new aq(5759091421972582892L));
      f.add(new aq(324119940074870526L));
      f.add(new aq(-7113961513396708124L));
      f.add(new aq(8313089567233526600L));
      f.add(new aq(5402006236328153418L));
      f.add(new aq(2281917103364138264L));
      f.add(new aq(-5844896642914644544L));
      f.add(new aq(2228858928760678572L));
      f.add(new aq(-7977279708062303940L));
      f.add(new aq(-2398960927440500202L));
      f.add(new aq(-7560445934563034298L));
      f.add(new aq(-1050830719960883464L));
      f.add(new aq(5117482814799633050L));
      f.add(new aq(1238087523731325736L));
      f.add(new aq(5665828441186312416L));
      f.add(new aq(-1307867924140686338L));
      f.add(new aq(8929124716443084784L));
      f.add(new aq(-5221792929957794160L));
      f.add(new aq(3886593472156072976L));
      f.add(new aq(-7126615030096876670L));
      f.add(new aq(-3533022398447172598L));
      f.add(new aq(-5655875899319079030L));
      f.add(new aq(4699396649288207616L));
      f.add(new aq(-9113038795815803648L));
      f.add(new aq(8273671630490575392L));
      f.add(new aq(4438775325587532580L));
      f.add(new aq(-3129995485231899994L));
      f.add(new aq(6484550178856332964L));
      f.add(new aq(2043894452534868070L));
      f.add(new aq(-4588378290666751914L));
      f.add(new aq(8316608637971429554L));
      f.add(new aq(8207008452918038978L));
      f.add(new aq(4667324938924239662L));
      f.add(new aq(7866020207962554590L));
      f.add(new aq(-6447574648399651326L));
      f.add(new aq(-5543858686903333258L));
      f.add(new aq(-4647528634183709622L));
      f.add(new aq(-6029635312669803128L));
      f.add(new aq(8225412038625221702L));
      f.add(new aq(-8301191223540267194L));
      f.add(new aq(2530860325609885502L));
      f.add(new aq(-8092012275987327878L));
      f.add(new aq(-1144117355964395878L));
      f.add(new aq(-8736531155553136512L));
      f.add(new aq(8824601294489335274L));
      f.add(new aq(-1523006590038933746L));
      f.add(new aq(-3334622767902296660L));
      f.add(new aq(-4809579858960362526L));
      f.add(new aq(-5758215457113754562L));
      f.add(new aq(1712601584521467406L));
      f.add(new aq(3111668980329836016L));
      f.add(new aq(7605210912826840448L));
      f.add(new aq(714338860872557296L));
      f.add(new aq(5980693504365243938L));
      f.add(new aq(-449804699560357604L));
      f.add(new aq(-758005170176904732L));
      f.add(new aq(-3266121097741133468L));
      f.add(new aq(-4125991880578901938L));
      f.add(new aq(-586037409895626416L));
      f.add(new aq(6275884409926672866L));
      f.add(new aq(4173901593891061320L));
      f.add(new aq(-5573888777082567300L));
      f.add(new aq(-458286621095352742L));
      f.add(new aq(-4467052206817978430L));
      f.add(new aq(2783732385483764952L));
      f.add(new aq(-788286973378237410L));
      f.add(new aq(-2273853989210393608L));
      e = (int[])e.clone();
      f.add(new aq(1481631602362052274L));
      f.add(new aq(-397334428046473758L));
      f.add(new aq(-4076640677661397198L));
      f.add(new aq(5582374679658537096L));
      f.add(new aq(-4398404618967418140L));
      f.add(new aq(-8315588238752625086L));
      f.add(new aq(4641033732674798244L));
      f.add(new aq(-247062112014215410L));
      f.add(new aq(-5468774050950508638L));
      f.add(new aq(-1102299574550363998L));
      f.add(new aq(6738532427537053338L));
      f.add(new aq(-7397601901944408336L));
      f.add(new aq(1175817259861506016L));
      f.add(new aq(7146662967995294506L));
      f.add(new aq(-3838703455189917794L));
      f.add(new aq(-8686398394062956400L));
      f.add(new aq(-4799135056488926848L));
      f.add(new aq(3852896963144629098L));
      f.add(new aq(4912956201604702698L));
      f.add(new aq(-1794918012241149536L));
      f.add(new aq(5056841887369287196L));
      f.add(new aq(7041005356771094734L));
      f.add(new aq(3127382535921082058L));
      f.add(new aq(-6165083314403151224L));
      f.add(new aq(-3562372764407358686L));
      f.add(new aq(4669463049849110036L));
      f.add(new aq(5967437144878705082L));
      f.add(new aq(2742584695871823320L));
      f.add(new aq(-8182989302921906222L));
      f.add(new aq(2749838392191364800L));
      f.add(new aq(-2946556149196678458L));
      f.add(new aq(-1954883478319062198L));
      f.add(new aq(-1783671364606925854L));
      f.add(new aq(5030039599827987848L));
      f.add(new aq(287351453072596716L));
      f.add(new aq(-3021436027964882940L));
      f.add(new aq(-3779777459046572670L));
      f.add(new aq(2484479024462153054L));
      f.add(new aq(3230200992621123468L));
      f.add(new aq(6579487440227862112L));
      f.add(new aq(-2598578011937706370L));
      f.add(new aq(-446085575506432468L));
      f.add(new aq(2178109842288712734L));
      f.add(new aq(7424235224136272578L));
      f.add(new aq(-8718440739704197790L));
      f.add(new aq(-4504679654013639760L));
      f.add(new aq(-8945586203738364716L));
      f.add(new aq(-6771670921805336170L));
      f.add(new aq(4580650473636125206L));
      f.add(new aq(-4554787144109142046L));
      f.add(new aq(1784514373452561770L));
      f.add(new aq(5758091941926464572L));
      f.add(new aq(-7089407933049550846L));
      f.add(new aq(-8682596974812464404L));
      f.add(new aq(8316082060684300190L));
      f.add(new aq(-137183729692351168L));
      f.add(new aq(-3075461558265217838L));
      f.add(new aq(-7806868210335623498L));
      f.add(new aq(3170722694038062718L));
      f.add(new aq(-6363053397402827406L));
      f.add(new aq(-2766735514111372730L));
      f.add(new aq(4326857362288679052L));
      f.add(new aq(4245356177514199120L));
      f.add(new aq(-4091279526183591496L));
      f.add(new aq(7330753003298606082L));
      f.add(new aq(1314451838873860762L));
      f.add(new aq(-3424309041291880246L));
      f.add(new aq(-3771861283626290804L));
      f.add(new aq(-2491692030290755634L));
      f.add(new aq(-5314528826174182430L));
      f.add(new aq(-2514992533821349662L));
      f.add(new aq(5070841892780098400L));
      f.add(new aq(-7035114970759502996L));
      f.add(new aq(5459420070020051690L));
      f.add(new aq(-2708956616191273792L));
      f.add(new aq(-8399798679790224552L));
      f.add(new aq(-1233091569265739290L));
      f.add(new aq(5240670546911309124L));
      f.add(new aq(-3344679568272099046L));
      f.add(new aq(-3038696018030981152L));
      f.add(new aq(-2750459113080626342L));
      f.add(new aq(-3777424420319318618L));
      f.add(new aq(5352625570647143466L));
      f.add(new aq(-2903713275551122018L));
      f.add(new aq(3696908480991052750L));
      f.add(new aq(-6251990722380621620L));
      f.add(new aq(2721092644333857008L));
      f.add(new aq(4080196735123304960L));
      f.add(new aq(3844316705937124980L));
      f.add(new aq(-2392198898006796378L));
      f.add(new aq(-8356885894531602462L));
      f.add(new aq(-2211878642569530750L));
      f.add(new aq(-8565411361648732442L));
      f.add(new aq(2452755116878814122L));
      f.add(new aq(7154956579124087646L));
      f.add(new aq(5637826717652610502L));
      f.add(new aq(3812199607376462732L));
      f.add(new aq(2018590722911800966L));
      f.add(new aq(909057085022448004L));
      f.add(new aq(7302612422056950626L));
      f.add(new aq(-1064176244788408322L));
      f.add(new aq(5628305568588683574L));
      e = (int[])e.clone();
      f.add(new aq(7133129247298504776L));
      f.add(new aq(5039678587589999068L));
      f.add(new aq(3600420735785471724L));
      f.add(new aq(-6160385567843630234L));
      f.add(new aq(-6083869911226474058L));
      f.add(new aq(2110852523533124354L));
      f.add(new aq(-7921156279702191628L));
      f.add(new aq(1099432781731316122L));
      f.add(new aq(-3415349045548046996L));
      f.add(new aq(-8154696591135884680L));
      f.add(new aq(-7604243652727338128L));
      f.add(new aq(-4615388012449990780L));
      f.add(new aq(-920873157908168278L));
      f.add(new aq(7357970361282512084L));
      f.add(new aq(-883397030412744644L));
      f.add(new aq(-2061734328380774612L));
      f.add(new aq(2976946780313403028L));
      f.add(new aq(-2095599236258410344L));
      f.add(new aq(-120594889712266190L));
      f.add(new aq(7973356310851754764L));
      f.add(new aq(-2463588341005342006L));
      f.add(new aq(1363338994858393390L));
      f.add(new aq(-5964672701632666550L));
      f.add(new aq(-7125902959213397724L));
      f.add(new aq(-6464773150078290496L));
      f.add(new aq(3584711197032270260L));
      f.add(new aq(3761409936783499922L));
      f.add(new aq(-4339504588295579664L));
      f.add(new aq(9130400478216494342L));
      f.add(new aq(-3231461979521660166L));
      f.add(new aq(-1686607727389509282L));
      f.add(new aq(5117152431810340816L));
      f.add(new aq(-8510397091890125142L));
      f.add(new aq(-7416271443715848384L));
      f.add(new aq(655185307979453742L));
      f.add(new aq(-6641283780967557736L));
      f.add(new aq(568845159507996436L));
      f.add(new aq(-7361272148328634700L));
      f.add(new aq(2537810123014832122L));
      f.add(new aq(3202533753276863116L));
      f.add(new aq(8177664170156262614L));
      f.add(new aq(7202833600197817932L));
      f.add(new aq(4046459235103161428L));
      f.add(new aq(-5192132508305426330L));
      f.add(new aq(-1079702661687913054L));
      f.add(new aq(-2483975026871135772L));
      f.add(new aq(-8220201749489032354L));
      f.add(new aq(3652607697021422252L));
      f.add(new aq(-5460270766079591902L));
      f.add(new aq(1295254565678655256L));
      f.add(new aq(4024949054254477654L));
      f.add(new aq(-2018479063625794640L));
      f.add(new aq(-4425594796812644944L));
      f.add(new aq(5307403882470164626L));
      f.add(new aq(3835415442626746744L));
      f.add(new aq(140778048901456688L));
      f.add(new aq(-4803281260829190746L));
      f.add(new aq(4632903524278729336L));
      f.add(new aq(5778266737644067504L));
      f.add(new aq(-3939659832132433274L));
      f.add(new aq(4333814272089810502L));
      f.add(new aq(-85307080871787512L));
      f.add(new aq(2274608309698610608L));
      f.add(new aq(1934340213454364316L));
      f.add(new aq(7508257280087659706L));
      f.add(new aq(-1751129573882143712L));
      f.add(new aq(-4162885896842258132L));
      f.add(new aq(-890796234195664854L));
      f.add(new aq(-6762089262715462634L));
      f.add(new aq(-5166617173336326954L));
      f.add(new aq(4535980303013694316L));
      f.add(new aq(-125818913186592930L));
      f.add(new aq(-3957410351985486998L));
      f.add(new aq(8915990996609480366L));
      f.add(new aq(8999666801399352676L));
      f.add(new aq(-1558714229975577446L));
      f.add(new aq(8030516322476686166L));
      f.add(new aq(-7912247955321160092L));
      f.add(new aq(4583949997726379802L));
      f.add(new aq(4768466300111928748L));
      f.add(new aq(6871847281769604812L));
      f.add(new aq(4256831926416626544L));
      f.add(new aq(8181493537889263110L));
      f.add(new aq(-3672138637834186074L));
      f.add(new aq(-5206067537018254990L));
      f.add(new aq(6269346022520595832L));
      f.add(new aq(1912708659195245300L));
      f.add(new aq(7497190970583365694L));
      f.add(new aq(-2635930768374900524L));
      f.add(new aq(-5610826452257199382L));
      f.add(new aq(-1001115702631074770L));
      f.add(new aq(-7076343465916169790L));
      f.add(new aq(-2283165701975134670L));
      f.add(new aq(-5403521813596320442L));
      f.add(new aq(6692518907313667602L));
      f.add(new aq(-2676648024098577906L));
      f.add(new aq(7220292499939074754L));
      f.add(new aq(3533642932633714094L));
      f.add(new aq(-3638908585891304622L));
      f.add(new aq(-6711235371380375118L));
      f.add(new aq(-4996300198388079306L));
      f.add(new aq(-3422292303626174136L));
      f.add(new aq(4410907520096207352L));
      f.add(new aq(-681126447918383534L));
      f.add(new aq(-4507130361769769908L));
      e = (int[])e.clone();
      f.add(new aq(-314083070318813772L));
      f.add(new aq(-3643685591411778282L));
      f.add(new aq(268071254005140598L));
      f.add(new aq(2423711414731566826L));
      f.add(new aq(-3180083238179757106L));
      f.add(new aq(-3245853194038327898L));
      f.add(new aq(2812563037004385676L));
      f.add(new aq(-6498286408391747340L));
      f.add(new aq(5818743963353244068L));
      f.add(new aq(8288177919451037062L));
      f.add(new aq(-2759616757804026500L));
      f.add(new aq(426418364795547226L));
      f.add(new aq(-409644587957840132L));
      f.add(new aq(-3216813032146703842L));
      f.add(new aq(5575235660440508290L));
      f.add(new aq(5946687798577123486L));
      f.add(new aq(1699178624990477444L));
      f.add(new aq(3459955210431939850L));
      f.add(new aq(-5682996873886921434L));
      f.add(new aq(821364454267605818L));
      f.add(new aq(-8222941043083440608L));
      f.add(new aq(-9076725160252207926L));
      f.add(new aq(8122841300068966568L));
      f.add(new aq(1841502322332935164L));
      f.add(new aq(-4411954853285453590L));
      f.add(new aq(-1378534063814391430L));
      f.add(new aq(8547239450001057956L));
      f.add(new aq(-5513618586499754460L));
      f.add(new aq(7746626567783069360L));
      f.add(new aq(7326810367591023832L));
      f.add(new aq(7065283671363254026L));
      f.add(new aq(7926840673455524732L));
      f.add(new aq(-2898518919554192508L));
      f.add(new aq(-7910972108032131536L));
      f.add(new aq(-4322946298833059182L));
      f.add(new aq(-8317517714232548626L));
      f.add(new aq(-8759516610065934196L));
      f.add(new aq(3775932930286516422L));
      f.add(new aq(-8722656802492496094L));
      f.add(new aq(7995948560548645444L));
      f.add(new aq(8151890443158598054L));
      f.add(new aq(4215653098443018136L));
      f.add(new aq(8316991717563074366L));
      f.add(new aq(-2275067401745417228L));
      f.add(new aq(9219728567966094988L));
      f.add(new aq(583992253504850362L));
      f.add(new aq(-882176157389518692L));
      f.add(new aq(8562466723614312814L));
      f.add(new aq(8032766728612007950L));
      f.add(new aq(-4170338054176619518L));
      f.add(new aq(-5308468975179259024L));
      f.add(new aq(4209561365525167826L));
      f.add(new aq(-6498949664298521364L));
      f.add(new aq(-5902730046165922836L));
      f.add(new aq(8671523060315945586L));
      f.add(new aq(-7474860021885650962L));
      f.add(new aq(-5950784002258104910L));
      f.add(new aq(3016394327065780546L));
      f.add(new aq(5540157996844367106L));
      f.add(new aq(-5958633304888464302L));
      f.add(new aq(1682498211968944672L));
      f.add(new aq(482477595605210182L));
      f.add(new aq(-1564216258266473000L));
      f.add(new aq(-1570801380697616182L));
      f.add(new aq(-2492041853354286352L));
      f.add(new aq(-6870208787277826700L));
      f.add(new aq(3012795449446388036L));
      f.add(new aq(737586450353328806L));
      f.add(new aq(8767371933965583948L));
      f.add(new aq(6727653275447912566L));
      f.add(new aq(450756926527203632L));
      f.add(new aq(7193590385281951946L));
      f.add(new aq(5061465586094689790L));
      f.add(new aq(-1536341559881653078L));
      f.add(new aq(7232597424229175922L));
      f.add(new aq(-2824329245150857362L));
      f.add(new aq(-5175807293430541062L));
      f.add(new aq(-9223280448195053100L));
      f.add(new aq(-9173116979887217764L));
      f.add(new aq(2753606127137387776L));
      f.add(new aq(-3866624218736094574L));
      f.add(new aq(-6454534032125318230L));
      f.add(new aq(7025371758053607614L));
      f.add(new aq(5502869872508722302L));
      f.add(new aq(-1071089031284839470L));
      f.add(new aq(-818118736073353948L));
      f.add(new aq(-8346736845902924702L));
      f.add(new aq(4853003656242912548L));
      f.add(new aq(5881430510730359344L));
      f.add(new aq(1301151008415570912L));
      f.add(new aq(-8906013434338351366L));
      f.add(new aq(4036212057894943560L));
      f.add(new aq(822379585787517116L));
      f.add(new aq(5513846881137705884L));
      f.add(new aq(5554126704882785158L));
      f.add(new aq(-8964450933915258192L));
      f.add(new aq(2541279483616443048L));
      f.add(new aq(5309941691510808082L));
      f.add(new aq(-7688926676061162758L));
      f.add(new aq(6079573701414205584L));
      f.add(new aq(6982748712441014560L));
      f.add(new aq(2385966531021942940L));
      f.add(new aq(-2364668337778483426L));
      f.add(new aq(-1438380174793320150L));
      f.add(new aq(-8563372177986326164L));
      f.add(new aq(8265952439355911636L));
      f.add(new aq(-6301569964700635920L));
      f.add(new aq(-6437133028444303118L));
      f.add(new aq(4230334893667030594L));
      f.add(new aq(-5473824403147429666L));
      f.add(new aq(-8613819353993677552L));
      f.add(new aq(6597660619206539214L));
      f.add(new aq(-4778860331917890666L));
      f.add(new aq(4211306267545263800L));
      f.add(new aq(3892270839374402960L));
      f.add(new aq(-2302375393700872446L));
      f.add(new aq(-4084579349199174228L));
      f.add(new aq(2331587326935813780L));
      f.add(new aq(4952147638350914512L));
      f.add(new aq(-2922633709140091174L));
      f.add(new aq(2484926996405039184L));
      f.add(new aq(1658582454190280606L));
      f.add(new aq(8647945089992821964L));
      f.add(new aq(3801129978099623682L));
      f.add(new aq(1791687952742625410L));
      f.add(new aq(8626501082140865134L));
      f.add(new aq(-58023084731626052L));
      f.add(new aq(76165677736961208L));
      f.add(new aq(5237790086926609182L));
      f.add(new aq(-7079523506394377214L));
      f.add(new aq(-1446529892848260786L));
      f.add(new aq(-1894101331349125006L));
      f.add(new aq(4135753888598927064L));
      f.add(new aq(8091846125957069260L));
      f.add(new aq(-1916527583635011682L));
      f.add(new aq(-823110221623855110L));
      f.add(new aq(-2209759349742027786L));
      f.add(new aq(7121092372542541948L));
      f.add(new aq(-3680805200078653076L));
      f.add(new aq(1647938603417403620L));
      f.add(new aq(-4209414708969412224L));
      f.add(new aq(-7126081713786970360L));
      f.add(new aq(-8317304073127145234L));
      f.add(new aq(6317723928922054886L));
      f.add(new aq(5960174296486795088L));
      f.add(new aq(5553692962314438132L));
      f.add(new aq(-4687573366456127646L));
      f.add(new aq(-6173334345335897870L));
      f.add(new aq(-1315160891571921598L));
      f.add(new aq(3007684050127710150L));
      f.add(new aq(-318673054063666486L));
      f.add(new aq(8347300089039995186L));
      f.add(new aq(2299727301175606588L));
      f.add(new aq(5955953970469904004L));
      f.add(new aq(-6445999941283986100L));
      f.add(new aq(-8927941572029596576L));
      f.add(new aq(-5037025626868044704L));
      f.add(new aq(6414136962984156534L));
      f.add(new aq(4612849206559146224L));
      f.add(new aq(-7541858931705209860L));
      f.add(new aq(2014051391261212342L));
      f.add(new aq(-2055987966733382744L));
      f.add(new aq(-5377469554685137568L));
      f.add(new aq(-3087727414258274852L));
      f.add(new aq(-525051391552478020L));
      f.add(new aq(2762190087395247654L));
      e = (int[])e.clone();
      f.add(new aq(-3139279655827470358L));
      f.add(new aq(4670992630077229284L));
      f.add(new aq(809783313896805232L));
      f.add(new aq(8056230795295348570L));
      f.add(new aq(-6997742526232254156L));
      f.add(new aq(-2144533630313558900L));
      f.add(new aq(-9193293423605033420L));
      f.add(new aq(-8221904012540022644L));
      f.add(new aq(-5565862050663892086L));
      f.add(new aq(-4676867181995718956L));
      f.add(new aq(-5560297762524947682L));
      f.add(new aq(-4411100632684326586L));
      f.add(new aq(1413029964455289458L));
      f.add(new aq(-6591547307684636672L));
      f.add(new aq(5862654573786770800L));
      f.add(new aq(3471200867978515198L));
      f.add(new aq(-6224301191110000618L));
      f.add(new aq(-2911164943054939606L));
      f.add(new aq(6342788776527735224L));
      f.add(new aq(-3711704060738230244L));
      f.add(new aq(-2635927027629935814L));
      f.add(new aq(-3280017911156883826L));
      f.add(new aq(5623356161917959694L));
      f.add(new aq(7429352257313863484L));
      f.add(new aq(2911997910186490502L));
      f.add(new aq(-239605343492393644L));
      f.add(new aq(4669020376462918684L));
      f.add(new aq(9023856153589985716L));
      f.add(new aq(5554102711294674458L));
      f.add(new aq(-2211496177920020344L));
      f.add(new aq(2902978982473657922L));
      f.add(new aq(-7826908980046392430L));
      f.add(new aq(-3176064137725587580L));
      f.add(new aq(-1725431211951793976L));
      f.add(new aq(5419264361959059886L));
      f.add(new aq(-6870249923477107558L));
      f.add(new aq(6762553485549327480L));
      f.add(new aq(344254376795665666L));
      f.add(new aq(-6452355671585343986L));
      f.add(new aq(-2581062003910666090L));
      f.add(new aq(-7711886477572487214L));
      f.add(new aq(3316073170145888190L));
      f.add(new aq(-7562433616335841630L));
      f.add(new aq(-7306869882669332690L));
      f.add(new aq(6230646379936720270L));
      f.add(new aq(2098399898953167584L));
      f.add(new aq(3030330565624595854L));
      f.add(new aq(-572834233167085892L));
      f.add(new aq(-2160957162444563304L));
      f.add(new aq(-8280208521888274676L));
      f.add(new aq(-4016527221883939106L));
      f.add(new aq(-2843861713014595672L));
      f.add(new aq(-1719559144392982768L));
      f.add(new aq(-2566370180465752490L));
      f.add(new aq(6105862157777757888L));
      f.add(new aq(5896492857150792992L));
      f.add(new aq(4275160284920198528L));
      f.add(new aq(1014170360861220144L));
      f.add(new aq(-5131290741891681740L));
      f.add(new aq(-4947802188367776858L));
      f.add(new aq(6448494915864173446L));
      f.add(new aq(-4234058042421908958L));
      f.add(new aq(-1166405051542848808L));
      f.add(new aq(-4278618005846111342L));
      f.add(new aq(-1117813022993143488L));
      f.add(new aq(4823570272730147114L));
      f.add(new aq(1920626634135951058L));
      f.add(new aq(-9196928209727315642L));
      f.add(new aq(5600337965717761462L));
      f.add(new aq(-4059622550789977904L));
      f.add(new aq(8620324322463444658L));
      f.add(new aq(-3525066180669299932L));
      f.add(new aq(-7363648534836952354L));
      f.add(new aq(6313327906194103532L));
      f.add(new aq(-9078624505916057020L));
      f.add(new aq(2783885209593048684L));
      f.add(new aq(7919034681459908924L));
      f.add(new aq(-1899781243126978680L));
      f.add(new aq(-1291057637357233412L));
      f.add(new aq(232700050160350498L));
      f.add(new aq(-622008121851539354L));
      f.add(new aq(4538081884604447066L));
      f.add(new aq(2545915532850920672L));
      e = (int[])e.clone();
      f.add(new aq(-3640004679037196354L));
      f.add(new aq(1884889557654580268L));
      f.add(new aq(3741999802521737552L));
      f.add(new aq(3394918249956639566L));
      f.add(new aq(-4973879735390959354L));
      f.add(new aq(-6344500330902882408L));
      f.add(new aq(-2990990515731477440L));
      f.add(new aq(-483359465648936318L));
      f.add(new aq(-2943245586996199962L));
      f.add(new aq(-3374021113633209402L));
      f.add(new aq(7947298934015215758L));
      f.add(new aq(5295857614332343712L));
      f.add(new aq(5239343295681798084L));
      f.add(new aq(8433178538126335906L));
      f.add(new aq(973899424889990066L));
      f.add(new aq(-6718860022291230588L));
      f.add(new aq(3692513884153463262L));
      f.add(new aq(3708524803226511410L));
      f.add(new aq(7545079605589295430L));
      f.add(new aq(-5614240516731525392L));
      f.add(new aq(-637334456744731894L));
      f.add(new aq(-688171292187747842L));
      f.add(new aq(5598693726362764464L));
      f.add(new aq(3979705688979752722L));
      f.add(new aq(6151896690720838458L));
      f.add(new aq(-8052331336985966608L));
      f.add(new aq(5976020597041594818L));
      f.add(new aq(-1041750745478475226L));
      f.add(new aq(-8827232246882064780L));
      f.add(new aq(-8989178943021644864L));
      f.add(new aq(-4517246171926156652L));
      f.add(new aq(2375950201058820090L));
      f.add(new aq(-1113355015409842486L));
      f.add(new aq(-2624135129521499756L));
      f.add(new aq(5129542025106617432L));
      f.add(new aq(-3623818592237728460L));
      f.add(new aq(4992968099437250984L));
      f.add(new aq(516319918491374672L));
      f.add(new aq(-356018436123398284L));
      f.add(new aq(-771834591955459046L));
      f.add(new aq(-718319842694523716L));
      f.add(new aq(5023481882976994858L));
      f.add(new aq(-4695531158537321394L));
      f.add(new aq(-5945402114208397742L));
      f.add(new aq(2521435325681528252L));
      f.add(new aq(-7469352700197899300L));
      f.add(new aq(6245508294283800666L));
      f.add(new aq(-618567586623406816L));
      f.add(new aq(-6503679699831402858L));
      f.add(new aq(-1179808520085044048L));
      f.add(new aq(4317346286341652096L));
      f.add(new aq(2532739511526032608L));
      f.add(new aq(-987056829493307022L));
      f.add(new aq(8289209624187533234L));
      f.add(new aq(1121511106101414592L));
      f.add(new aq(2213322097569589860L));
      f.add(new aq(2732416247116542812L));
      f.add(new aq(-7283946830706141584L));
      f.add(new aq(2032052239859771966L));
      f.add(new aq(-4083640246079737924L));
      f.add(new aq(-7795078215125779306L));
      f.add(new aq(5486435641709883526L));
      f.add(new aq(-9220595184839750936L));
      f.add(new aq(-1057943627743787424L));
      f.add(new aq(545574734581625452L));
      f.add(new aq(2134925755634583954L));
      f.add(new aq(1839756620401311022L));
      f.add(new aq(3195136026142164520L));
      f.add(new aq(2116587214002503500L));
      f.add(new aq(7397187098238433230L));
      f.add(new aq(-1395777588308017778L));
      f.add(new aq(149077159214029842L));
      f.add(new aq(-1660451846144251940L));
      f.add(new aq(2191200541420909662L));
      f.add(new aq(-2005508729136805816L));
      f.add(new aq(8004212301832087012L));
      f.add(new aq(1009333179178567588L));
      f.add(new aq(-1658245465865439102L));
      f.add(new aq(-3301875833747887238L));
      f.add(new aq(-3491692072184545256L));
      f.add(new aq(-1072406583689795154L));
      f.add(new aq(4900009290327476172L));
      f.add(new aq(-5460127958402963482L));
      f.add(new aq(-6861817602841200308L));
      f.add(new aq(-5871386131953935940L));
      f.add(new aq(-9056547886229861098L));
      f.add(new aq(335752350256538302L));
      f.add(new aq(-7631276313488247536L));
      f.add(new aq(-7325402803775458482L));
      f.add(new aq(-5087830833195904638L));
      f.add(new aq(-7164913511531685326L));
      f.add(new aq(-3961259636649207442L));
      e = new int[]{
         -52,
         -23,
         -59,
         -27,
         -45,
         -43,
         -6,
         -37,
         -21,
         -19,
         -35,
         -28,
         6,
         -6,
         -48,
         -10,
         -17,
         -4,
         -45,
         6,
         -40,
         4,
         -18,
         -35,
         23,
         10,
         -29,
         -14,
         19,
         21,
         27,
         -23,
         -10,
         17,
         -1,
         1,
         -1,
         1,
         -18,
         28,
         18,
         14,
         10,
         -16,
         37,
         35,
         -1,
         1,
         43,
         45,
         -1,
         1,
         52,
         -4,
         23,
         29,
         18,
         4,
         35,
         16,
         40,
         59,
         48,
         45
      };
   }
}
