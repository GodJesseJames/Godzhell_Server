import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ObjectConverter {

    public static void main(String[] args) {

        String input = """
                     makeGlobalObject(2610, 3265, 75, 0, 0);//dino chest
                                                      	       			   makeGlobalObject(3078, 3491, 4123, 0, 10);//Gs mini game chest -- Start of GS mini game Joker zero
                                                      		   			   makeGlobalObject(3045, 3750, 4128, 0, 10);//Chest for teleport
                                                      		   			   makeGlobalObject(3079, 3497, 848, -2, 10);//Spear
                                                      		   			   makeGlobalObject(3044, 3749, 7409, 0, 10);//Barrel 1
                                                      		   			   makeGlobalObject(3045, 3749, 7409, 0, 10);//Barrel 2
                                                      		   			   makeGlobalObject(3046, 3749, 7409, 0, 10);//Barrel 3
                                                      		   			   makeGlobalObject(3047, 3749, 7409, 0, 10);//Barrel 4
                                                      		   			   makeGlobalObject(3048, 3749, 7409, 0, 10);//Barrel 5
                                                      		   			   makeGlobalObject(3048, 3748, 7409, 0, 10);//Barrel 6
                                                      		   			   makeGlobalObject(3048, 3747, 7409, 0, 10);//Barrel 7
                                                      		   			   makeGlobalObject(3048, 3746, 7409, 0, 10);//Barrel 8
                                                      		   			   makeGlobalObject(3048, 3745, 7409, 0, 10);//Barrel 9
                                                      		   			   makeGlobalObject(3048, 3744, 7409, 0, 10);//Barrel 10
                                                      		   			   makeGlobalObject(3048, 3743, 7409, 0, 10);//Barrel 11
                                                      		   			   makeGlobalObject(3048, 3742, 7409, 0, 10);//Barrel 12
                                                      		   			   makeGlobalObject(3048, 3741, 7409, 0, 10);//Barrel 13
                                                      		   			   makeGlobalObject(3047, 3741, 7409, 0, 10);//Barrel 14
                                                      		   			   makeGlobalObject(3046, 3741, 7409, 0, 10);//Barrel 15
                                                      		   			   makeGlobalObject(3045, 3741, 7409, 0, 10);//Barrel 16
                                                      		   			   makeGlobalObject(3044, 3741, 7409, 0, 10);//Barrel 17
                                                      		   			   makeGlobalObject(3044, 3742, 7409, 0, 10);//Barrel 18
                                                      		   			   makeGlobalObject(3044, 3743, 7409, 0, 10);//Barrel 19
                                                      		   			   makeGlobalObject(3044, 3744, 7409, 0, 10);//Barrel 20
                                                      		   			   makeGlobalObject(3044, 3745, 7409, 0, 10);//Barrel 21
                                                      		   			   makeGlobalObject(3044, 3746, 7409, 0, 10);//Barrel 22
                                                      		   			   makeGlobalObject(3044, 3747, 7409, 0, 10);//Barrel 23
                                                      		   			   makeGlobalObject(3044, 3748, 7409, 0, 10);//Barrel 24
                                                      		   			   makeGlobalObject(3044, 3750, 7409, 0, 10);//Barrel 25
                                                      		   			   makeGlobalObject(3044, 3751, 7409, 0, 10);//Barrel 26
                                                      		   			   makeGlobalObject(3046, 3750, 7409, 0, 10);//Barrel 27
                                                      		   			   makeGlobalObject(3046, 3751, 7409, 0, 10);//Barrel 28
                                                      		   			   makeGlobalObject(3046, 3752, 7409, 0, 10);//Barrel 29
                                                      		   			   makeGlobalObject(3045, 3752, 7409, 0, 10);//Barrel 30
                                                      			                   makeGlobalObject(3044, 3752, 7409, 0, 10);//Barrel 31 -- End of GS mini game Joker zero
                                                                                                 makeGlobalObject(3036, 3652, 7288,-4, 10);//door for Clan Wars
                                                      	       makeGlobalObject(3306, 3204, 2783, 0, 10);//anvil
                                                      	       makeGlobalObject(3356, 3416, 2565, -3, 10);//silver stall
                                                      	       makeGlobalObject(2768, 2756, 362, -3, 10);//barrel
                                                                     makeGlobalObject(3565, 3095, 3496, 0, 10);//portal
                                                                     makeGlobalObject(3303, 3123, 2472, 0, 10);//portal
                                                                     makeGlobalObject(2901, 3557, 2213, 0, 10);//bank
                                                                     makeGlobalObject(3098, 3505, 7319, 0, 10);//memberportal
                                                                     makeGlobalObject(3116, 9846, 2213, 0, 10);//bankz
                                                                     makeGlobalObject(2605, 3157, 2213, -1, 10);//banks
                                                                     makeGlobalObject(2976, 3402, 1276, -1, 10);//regtree
                                                                     makeGlobalObject(2982, 3398, 1308, -1, 10);//willowtree
                                                                     makeGlobalObject(2982, 3403, 1307, -1, 10);//mapletree
                                                                     makeGlobalObject(2978, 3404, 1309, -1, 10);//yewtree
                                                                     makeGlobalObject(2979, 3402, 1306, -1, 10);//magictree
                                                                     makeGlobalObject(3114, 9836, 61, 0, 10);//altar
                                                                     makeGlobalObject(3121, 9838, 2513, 0, 10);//target
                                                                     makeGlobalObject(3469, 9488, 76, -3, 10);//kalphitechest
                                                                     makeGlobalObject(3054, 3437, 4483, 0, 10);//bankchest
                                                                     makeGlobalObject(3096, 3468, 767, 0, 10);//chest
                                                                     makeGlobalObject(3426, 3536, 2213, -1, 10);//bankbooth
                                                      	       makeGlobalObject(3088, 3520, 2213, 0, 10);//bankbooth
                                                      	       makeGlobalObject(3084, 3520, 2213, 0, 10);//bankbooth
                                                      	       makeGlobalObject(2896, 3531, 2213, 0, 10);//bankbooth
                                                      	       makeGlobalObject(2895, 3531, 2213, 0, 10);//bankbooth
                                                      	       makeGlobalObject(2894, 3531, 2213, 0, 10);//bankbooth
                                                      	       makeGlobalObject(2893, 3531, 2213, 0, 10);//bankbooth
                                                      	       makeGlobalObject(2892, 3531, 2213, 0, 10);//bankbooth
                                                      	       makeGlobalObject(2891, 3531, 2213, 0, 10);//bankbooth
                                                                     makeGlobalObject(2890, 3531, 2213, 0, 10);//bankbooth
                                                                     makeGlobalObject(3377, 9820, 4408, -1, 10);//demoniacportal
                                                      	       makeGlobalObject(3101, 3843, 2465, -1, 10);//undeadportal
                                                      	       makeGlobalObject(2732, 3474, 2468, -1, 10);//demonialportal
                                                      	       makeGlobalObject(3105, 3927, 2467, -1, 10);//demonialportal
                                                                     makeGlobalObject(3102, 3928, 4126, 0, 10);//demoniac chest
                                                                     makeGlobalObject(3228, 3438, 2783, -3, 10);//anvil
                                                                     makeGlobalObject(3303, 3651, 2213, 0, 10);//bankbooth
                                                                     makeGlobalObject(2964, 3394, 2213, 0, 10);//bankbooth
                                                                     makeGlobalObject(2965, 3394, 2213, 0, 10);//bankbooth
                                                                     makeGlobalObject(2966, 3394, 2213, 0, 10);//bankbooth
                                                                     makeGlobalObject(2967, 3394, 2213, 0, 10);//bankbooth
                                                                     makeGlobalObject(2969, 3384, 4876, 0, 10);
                                                                     makeGlobalObject(2969, 3381, 4878, 0, 10);
                                                                     makeGlobalObject(2961, 3383, 4877, 0, 10);
                                                                     makeGlobalObject(2961, 3380, 2562, 1, 10);
                                                                     makeGlobalObject(2965, 3376, 2560, 0, 10);
                                                                     makeGlobalObject(2959, 3381, 76, -1, 10);//kalphitechest
                                                                     makeGlobalObject(2964, 3008, 3323, 0, 10);//bankbooth
                                                                     makeGlobalObject(2964, 3007, 3323, 0, 10);//bankbooth
                                                                     makeGlobalObject(2964, 3006, 3323, 0, 10);//bankbooth
                                                                     makeGlobalObject(2964, 3005, 3323, 0, 10);//bankbooth
                                                      	       makeGlobalObject(2965, 3353, 2213, 0, 10);//bankbooth
                                                      	       makeGlobalObject(2964, 3353, 2213, 0, 10);//bankbooth
                
                                                      	       makeGlobalObject(3034, 3404, 2213, 0, 10);//bankbooth
                                                                     makeGlobalObject(3241, 3520, 2213, -1, 10);//bankbooth
                                                      	       makeGlobalObject(2348, 3171, 2213, -1, 10);//bankbooth
                                                      	       makeGlobalObject(2348, 3172, 2213, -1, 10);//bankbooth
                                                                     makeGlobalObject(2335, 3179, 299, 0, 10);//haystack
                                                                     makeGlobalObject(2340, 3168, 2416, -1, 10);//strength
                                                                     makeGlobalObject(2330, 3171, 75, -3, 10);//chest
                                                                     makeGlobalObject(2343, 3169, 1306, -1, 10);//magictree
                                                                     makeGlobalObject(2343, 3174, 1306, -1, 10);//magictree
                                                                     makeGlobalObject(2340, 3179, 61, 0, 10);//altar
                                                      	       makeGlobalObject(3093, 3506, 409, 0, 10);//altar
                                                                     makeGlobalObject(3302, 3485, 1308, -1, 10);//willowtree
                                                                     makeGlobalObject(3301, 3485, 1308, -1, 10);//willowtree
                                                                     makeGlobalObject(3300, 3485, 1308, -1, 10);//willowtree
                                                                     makeGlobalObject(2299, 3483, 1307, -1, 10);//mapletree
                                                                     makeGlobalObject(3295, 3482, 1307, -1, 10);//mapletree
                                                                     makeGlobalObject(3301, 3487, 1309, -1, 10);//yewtree
                                                                     makeGlobalObject(3298, 3484, 1306, -1, 10);//magictree
                                                                     makeGlobalObject(2605, 4773, 8151, -1, 10);//magictree
                                                                     makeGlobalObject(2603, 4773, 8151, -1, 10);//magictree
                                                      	       makeGlobalObject(3564, 3289, 2213, 0, 10);//bankbooth
                                                                     makeGlobalObject(2536, 4717, 3323, 0, 10);//bankbooth
                                                      	       makeGlobalObject(2536, 4716, 2213, 0, 10);//bankbooth
                                                      	       makeGlobalObject(2273, 4696, 2213, 0, 10);//bankbooth
                                                      	       makeGlobalObject(2260, 4702, 2478, 0, 10);//air alter
                                                      	       makeGlobalObject(2267, 4704, 2480, 0, 10);//water alter
                                                      	       makeGlobalObject(2272, 4704, 2481, 0, 10);//earth alter
                                                      	       makeGlobalObject(2277, 4705, 2482, 0, 10);//fire alter
                                                      	       makeGlobalObject(2280, 4705, 2483, 0, 10);//body alter
                                                      	       makeGlobalObject(2283, 4687, 2484, 0, 10);//cosmic alter
                                                      	       makeGlobalObject(2272, 4686, 2487, 0, 10);//chaos alter
                                                      	       makeGlobalObject(2267, 4686, 2486, 0, 10);//nat alter
                                                      	       makeGlobalObject(2260, 4686, 2485, 0, 10);//law alter
                                                      	       makeGlobalObject(2261, 4697, 2479, 0, 10);//idk alter
                                                      	       makeGlobalObject(2281, 4697, 2488, 0, 10);//maybe alter
                                                      	       makeGlobalObject(2282, 4694, 2489, 0, 10);//maybe alter
                                                      	       makeGlobalObject(2262, 4693, 2490, 0, 10);//maybe alter
                                                                     makeGlobalObject(3387, 3231, 2213, -1, 10);//bankbooth
                                                                     makeGlobalObject(3387, 3233, 2213, -1, 10);//bankbooth
                                                                     makeGlobalObject(3365, 3231, 2213, -1, 10);//bankbooth
                                                                     makeGlobalObject(3365, 3233, 2213, -1, 10);//bankbooth
                                                                     makeGlobalObject(3383, 3226, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3383, 3227, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3383, 3228, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3383, 3229, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3383, 3230, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3383, 3231, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3383, 3233, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3383, 3234, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3383, 3235, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3383, 3236, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3383, 3237, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3383, 3238, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3369, 3226, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3369, 3227, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3369, 3228, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3369, 3229, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3369, 3230, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3369, 3231, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3369, 3233, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3369, 3234, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3369, 3235, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3369, 3236, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3369, 3237, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(3369, 3238, 362, -1, 10);//BHWALL
                                                                     makeGlobalObject(1824, 4840, 1815, -1, 10);//tele
                                                                     makeGlobalObject(3042, 9763, 450, -1, 10);//ess
                                                                     makeGlobalObject(3047, 9765, 2107, -1, 10);//runerock
                                                                     makeGlobalObject(3051, 9772, 11666, -1, 10);//big thingy
                                                      	       makeGlobalObject(3364, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3363, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3362, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3361, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3360, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3359, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3358, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3357, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3356, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3355, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3354, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3353, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3352, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3351, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3350, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3349, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3347, 3007, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3347, 3006, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3347, 3005, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3347, 3004, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3347, 3003, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3347, 3002, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3347, 3001, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3347, 3000, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3347, 2999, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3354, 2939, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3353, 2939, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3352, 2939, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3351, 2939, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3350, 2939, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3349, 2939, 362, -3, 10);//barrel
                                                                     makeGlobalObject(3365, 2971, 2213, -1, 10);//bankbooth
                                                                     makeGlobalObject(3365, 2970, 2213, -1, 10);//bankbooth
                                                                     makeGlobalObject(3365, 2968, 2213, -1, 10);//bankbooth
                                                                     makeGlobalObject(3365, 2973, 2213, -1, 10);//bankbooth
                                                                     makeGlobalObject(3365, 2969, 2213, -1, 10);//bankbooth
                                                                     makeGlobalObject(3093, 3482, 4149, -1, 10);//stew
                                                                     makeGlobalObject(3096, 3482, 4149, -1, 10);//stew
                                                                     makeGlobalObject(3091, 3482, 4149, -1, 10);//stew
                                                      	       makeGlobalObject(3087, 3486, 3192, -1, 10);//Scoreboard
                                                                     makeGlobalObject(3279, 3501, 2213, 0, 10);//bankbooth
                                                                     makeGlobalObject(3277, 3518, 2213, 0, 10);//bankbooth
                                                                     makeGlobalObject(3272, 3518, 2213, 0, 10);//bankbooth
                                                      	       makeGlobalObject(3272, 3519, 362, 0, 10);//barrel
                                                      	       makeGlobalObject(3272, 3520, 362, 0, 10);//barrel
                                                      	       makeGlobalObject(3276, 3519, 362, 0, 10);//barrel
                                                      	       makeGlobalObject(3276, 3520, 362, 0, 10);//barrel
                                                                     makeGlobalObject(2468, 3179, 4150, 0, 10);//portal
                                                                     makeGlobalObject(2469, 3179, 4151, 0, 10);//portal
                                                                     makeGlobalObject(2894, 3538, 4152, 0, 10);//portal
                                                                     makeGlobalObject(2893, 3538, 4153, 0, 10);//portal
                                                                     makeGlobalObject(2892, 3538, 4154, 0, 10);//portal
                                                                     makeGlobalObject(2470, 3177, 4155, 0, 10);//portal
                                                                     makeGlobalObject(2471, 3177, 4156, 0, 10);//portal
                                                                     makeGlobalObject(2889, 3538, 4157, 0, 10);//portal
                                                                     makeGlobalObject(2888, 3538, 2465, 0, 10);//portal
                                                                     makeGlobalObject(2471, 3179, 2474, 0, 10);//portal
                                                                     makeGlobalObject(3080, 3506, 6836, 0, 10);//jail
                                                                     makeGlobalObject(3215, 2957, 6425, 0, 10);//mirror4dt
                                                                     makeGlobalObject(3217, 2955, 6425, 0, 10);//mirror4dt
                                                                     makeGlobalObject(3215, 2952, 6425, 0, 10);//mirror4dt
                                                                     makeGlobalObject(3212, 2952, 6425, 0, 10);//mirror4dt
                                                                     makeGlobalObject(3211, 2955, 6425, 0, 10);//mirror4dt
                                                                     makeGlobalObject(3212, 2957, 6425, 0, 10);//mirror4dt
                                                                     makeGlobalObject(3543, 3436, 2213, 0, 10);//bank4dt
                                                                     makeGlobalObject(3846, 3678, 2213, 0, 10);//bank4dt
                                                                     makeGlobalObject(2546, 3422, 2213, 0, 10);//bank4dt
                                                                     makeGlobalObject(3205, 9380, 2213, 0, 10);//bankbooth
                                                                     makeGlobalObject(2582, 4518, 4387, -1, 10);
                                                                     makeGlobalObject(2587, 4518, 4388, -1, 10);
                                                      	       makeGlobalObject(3093, 3933, 362, -3, 10);//barrel
                                                      	       makeGlobalObject(3093, 3934, 362, -3, 10);//barrel
                                                      //skillz
                                                              makeGlobalObject(3257, 3290, 2213, 1, 10); // bank
                                                              makeGlobalObject(3257, 3291, 2213, 1, 10); // bank
                                                              makeGlobalObject(3257, 3288, 2213, 1, 10); // bank
                                                              makeGlobalObject(3257, 3287, 2213, 1, 10); // bank
                                                              makeGlobalObject(3252, 3291, 2783, 0, 10); // anvil
                                                              makeGlobalObject(3252, 3289, 2783, 0, 10); // anvil
                                                              makeGlobalObject(3256, 3292, 2728, 0, 10); // Range
                                                              makeGlobalObject(3254, 3292, 2728, 0, 10); // Range
                                                              makeGlobalObject(3256, 3285, 2380, -1, 10); // Range
                                                      		//train
                                                      		        makeGlobalObject(3114, 9850, 2213, 0, 10); // bank
                                                              makeGlobalObject(3115, 9850, 2213, 0, 10); // bank
                                                              makeGlobalObject(3116, 9850, 2213, 0, 10); // bank
                                                              makeGlobalObject(3117, 9850, 2213, 0, 10); // bank
                                                              makeGlobalObject(3118, 9850, 2213, 0, 10); // bank
                                                              makeGlobalObject(3119, 9850, 2213, 0, 10); // bank
                                                              makeGlobalObject(3120, 9850, 2213, 0, 10); // bank
                                                              makeGlobalObject(3121, 9850, 2213, 0, 10); // bank
                                                              makeGlobalObject(3116, 9846, 2213, 0, 10); // bank
                                                              //wc
                                                      		makeGlobalObject(2459, 3178, 2213, 0, 10); // bank
                                                      		makeGlobalObject(2460, 3178, 2213, 0, 10); // bank
                                                      		makeGlobalObject(2461, 3178, 2213, 0, 10); // bank
                                                      		makeGlobalObject(2462, 3178, 2213, 0, 10); // bank
                                                      		makeGlobalObject(2467, 3177, 6552, 0, 10); // Ancient Alter
                                                      		makeGlobalObject(2465, 3172, 11666, -1, 10);// Furnace
                                                      		makeGlobalObject(2474, 3192, 1306, -1, 10); // magictree
                                                      		makeGlobalObject(2465, 3185, 2106, -1, 10); // runerock
                                                      		makeGlobalObject(2465, 3184, 2098, -1, 10); // runerock
                                                      		makeGlobalObject(2464, 3183, 2091, -1, 10); // runerock
                                                      		makeGlobalObject(2463, 3183, 2096, -1, 10); // runerock
                                                          makeGlobalObject(2462, 3184, 2093, -1, 10);
                                                          makeGlobalObject(2462, 3185, 2094, -1, 10);
                                                          makeGlobalObject(2463, 3186, 2102, -1, 10);
                                                      //hang\s
                                                      	    makeGlobalObject(2385, 3485, 2213, 1, 10); // bank
                                                      	    makeGlobalObject(2385, 3486, 2213, 1, 10); // bank
                                                      	    makeGlobalObject(2385, 3487, 2213, 1, 10); // bank
                                                      	    makeGlobalObject(2385, 3488, 2213, 1, 10); // bank
                                                      	    makeGlobalObject(2385, 3489, 2213, 1, 10); // bank
                                                      	    makeGlobalObject(2385, 3490, 2213, 1, 10); // bank
                                                      	    makeGlobalObject(2385, 3491, 2213, 1, 10); // bank
                                                      	    makeGlobalObject(2389, 3489, 7409, 0, 10);
                                                      	    makeGlobalObject(2389, 3490, 7409, 0, 10);
                                                      	    makeGlobalObject(2389, 3491, 7409, 0, 10);
                                                      	    makeGlobalObject(2389, 3492, 7409, 0, 10);
                                                      	    makeGlobalObject(2389, 3493, 7409, 0, 10);
                                                      	    makeGlobalObject(2389, 3494, 7409, 0, 10);
                                                      	    makeGlobalObject(2389, 3495, 7409, 0, 10);
                                                      	    makeGlobalObject(2389, 3486, 7409, 0, 10);
                                                      	    makeGlobalObject(2389, 3485, 7409, 0, 10);
                                                      	    makeGlobalObject(2389, 3484, 7409, 0, 10);
                                                      	    makeGlobalObject(2389, 3483, 7409, 0, 10);
                                                      	    makeGlobalObject(2389, 3482, 7409, 0, 10);
                                                      	    makeGlobalObject(2389, 3481, 7409, 0, 10);
                                                      	    makeGlobalObject(2386, 3492, 2466, 0, 10);
                                                      	    //west
                                                      	    makeGlobalObject(3022, 3454, 2213, 1, 10); // bank
                                                      	    makeGlobalObject(3022, 3453, 2213, 1, 10); // bank
                                                      	    makeGlobalObject(3022, 3452, 2213, 1, 10); // bank
                                                      	    makeGlobalObject(3022, 3451, 2213, 1, 10); // bank
                                                      	    makeGlobalObject(3022, 3450, 2213, 1, 10); // bank
                                                      	    makeGlobalObject(3022, 3449, 2213, 1, 10); // bank
                                                      		makeGlobalObject(3016, 3461, 1306, -1, 10); // magictree
                                                      	    makeGlobalObject(2984, 3466, 884, 1, 10); //well
                                                      	    //partyhat
                                                      		makeGlobalObject(3237, 3209, 404, -3, 10);//block
                                                      		makeGlobalObject(3236, 3209, 404, -3, 10);//block
                                                      		makeGlobalObject(3235, 3209, 404, -3, 10);//block
                                                      		makeGlobalObject(3234, 3209, 404, -3, 10);//block
                                                      		makeGlobalObject(3206, 3222, 4113, -3, 10);//chest
                                                      		makeGlobalObject(3237, 3201, 5259, -2, 10);//Ghostly portal
                                                      		///lumbybanks
                                                      		               makeGlobalObject(3222, 3217, 2213, 0, 10);//bank
                                                                     makeGlobalObject(3221, 3217, 2213, 0, 10);//bank
                                                                     makeGlobalObject(3222, 3220, 2213, 0, 10);//bank
                                                                     makeGlobalObject(3221, 3220, 2213, 0, 10);//bank
                                                      //edge
                                                                     makeGlobalObject(3094, 3499, 2213, 1, 10);//Bank
                                                                     makeGlobalObject(3094, 3498, 2213, 1, 10);//Bank
                                                                     makeGlobalObject(3094, 3497, 2213, 1, 10);//Bank
                                                                     makeGlobalObject(3095, 3496, 2213, 0, 10);//Bank
                                                                     makeGlobalObject(3096, 3496, 2213, 0, 10);//Bank
                                                                     makeGlobalObject(3097, 3496, 2213, 1, 10);//Bank
                                                                     makeGlobalObject(3097, 3495, 2213, 1, 10);//Bank
                                                                     makeGlobalObject(3097, 3494, 2213, 1, 10);//Bank
                                                                     makeGlobalObject(3097, 3493, 2213, 1, 10);//Bank
                                                                     makeGlobalObject(3097, 3492, 2213, 1, 10);//Bank
                                                                     makeGlobalObject(3097, 3491, 2213, 1, 10);//Bank
                                                                     makeGlobalObject(3096, 3491, 2213, 0, 10);//Bank
                                                                     makeGlobalObject(3095, 3491, 2213, 0, 10);//Bank
                                                                     makeGlobalObject(3094, 3490, 2213, 1, 10);//Bank
                                                                     makeGlobalObject(3094, 3489, 2213, 1, 10);//Bank
                                                                     makeGlobalObject(3094, 3488, 2213, 1, 10);//Bank
                                                                     makeGlobalObject(3094, 3493, 564, 1, 10);//Bank
                                                                     makeGlobalObject(3095, 3493, 563, -1, 10);//Bank
                                                                     makeGlobalObject(3094, 3494, 562, 1, 10);//Bank
                                                                     makeGlobalObject(3095, 3494, 566, -1, 10);//Bank
                                                                     makeGlobalObject(3092, 3492, 10, 1, 10);//Bank
                                                                     makeGlobalObject(3094, 3500, 4078, 1, 10);//Bank
                                                                     makeGlobalObject(3095, 3500, 4078, 1, 10);//Bank
                                                                     makeGlobalObject(3096, 3500, 4078, 1, 10);//Bank
                                                                     makeGlobalObject(3097, 3500, 4078, 1, 10);//Bank
                                                                     makeGlobalObject(3098, 3500, 4078, 1, 10);//Bank
                                                                     makeGlobalObject(3099, 3500, 4089, 1, 10);//Bank
                                                                     makeGlobalObject(3099, 3499, 4078, 2, 10);//Bank
                                                                     makeGlobalObject(3099, 3498, 4078, 2, 10);//Bank
                                                                     makeGlobalObject(3099, 3497, 4078, 2, 10);//Bank
                                                                     makeGlobalObject(3099, 3496, 4078, 2, 10);//Bank
                                                                     makeGlobalObject(3099, 3495, 4078, 2, 10);//Bank
                                                                     makeGlobalObject(3099, 3494, 4078, 2, 10);//Bank
                                                                     makeGlobalObject(3099, 3493, 4078, 2, 10);//Bank
                                                                     makeGlobalObject(3099, 3492, 4078, 2, 10);//Bank
                                                                     makeGlobalObject(3099, 3491, 4078, 2, 10);//Bank
                                                                     makeGlobalObject(3099, 3490, 4078, 2, 10);//Bank
                                                                     makeGlobalObject(3099, 3489, 4078, 2, 10);//Bank
                                                                     makeGlobalObject(3099, 3488, 4078, 2, 10);//Bank
                                                                     makeGlobalObject(3099, 3487, 4089, 2, 10);//Bank
                                                                     makeGlobalObject(3098, 3487, 4078, -1, 10);//Bank
                                                                     makeGlobalObject(3097, 3487, 4078, -1, 10);//Bank
                                                                     makeGlobalObject(3096, 3487, 4078, -1, 10);//Bank
                                                                     makeGlobalObject(3095, 3487, 4078, -1, 10);//Bank
                                                                     makeGlobalObject(3094, 3487, 4078, -1, 10);//Bank
                                                                     makeGlobalObject(3093, 3487, 4078, -1, 10);//Bank
                                                                     makeGlobalObject(3092, 3487, 4078, -1, 10);//Bank
                                                                     makeGlobalObject(3091, 3487, 4078, -1, 10);//Bank
                                                                     makeGlobalObject(3090, 3487, 4089, -1, 10);//Bank
                                                                     makeGlobalObject(3090, 3488, 4078, 0, 10);//Bank
                                                                     makeGlobalObject(3090, 3489, 4089, 0, 10);//Bank
                                                                     makeGlobalObject(3090, 3492, 4089, -1, 10);//Bank
                                                                     makeGlobalObject(3090, 3493, 4078, 0, 10);//Bank
                                                                     makeGlobalObject(3090, 3497, 4078, 0, 10);//Bank
                                                                     makeGlobalObject(3090, 3498, 4078, 0, 10);//Bank
                                                                     makeGlobalObject(3090, 3499, 4078, 0, 10);//Bank
                                                                     makeGlobalObject(3090, 3500, 4089, 0, 10);//Bank
                                                                     makeGlobalObject(3091, 3500, 4078, 1, 10);//Bank
                                                          // godwars
                                                          makeGlobalObject(2862, 3756, 2213, 0, 10); // bank
                                                          // mine
                                                          makeGlobalObject(3270, 3347, 2213, 1, 10); // bank
                                                          makeGlobalObject(3270, 3348, 2213, 1, 10); // bank
                                                          makeGlobalObject(3270, 3349, 2213, 1, 10); // bank
                                                          makeGlobalObject(3270, 3350, 2213, 1, 10); // bank
                                                          makeGlobalObject(3270, 3351, 2213, 1, 10); // bank
                                                          makeGlobalObject(3265,3346, 2783, 2, 10); // bank
                                                          makeGlobalObject(3263, 3346, 2783, 2, 10); // bank
                                                          //at 3300 3300
                                                          makeGlobalObject(3300, 3306, 2213, 0, 10); // bank
                                                          makeGlobalObject(3301, 3306, 2213, 0, 10); // bank
                                                          makeGlobalObject(3302, 3306, 2213, 0, 10); // bank
                                                          makeGlobalObject(3303, 3306, 2213, 0, 10); // bank
                                                          makeGlobalObject(3306, 3303, 362, 0, 10); // barrel
                                                          makeGlobalObject(3305, 3303, 362, 0, 10); // barrel
                                                          makeGlobalObject(3304, 3303, 362, 0, 10); // barrel
                                                          makeGlobalObject(3303, 3303, 362, 0, 10); // barrel
                                                          makeGlobalObject(3300, 3303, 362, 0, 10); // barrel
                                                          makeGlobalObject(3299, 3303, 362, 0, 10); // barrel
                                                          makeGlobalObject(3298, 3303, 362, 0, 10); // barrel
                                                          makeGlobalObject(3297, 3303, 362, 0, 10); // barrel
                                                          makeGlobalObject(3296, 3303, 362, 0, 10); // barrel
                                                          makeGlobalObject(3295, 3303, 362, 0, 10); // barrel
                                                          makeGlobalObject(3301, 3296, 362, 0, 10); // barrel
                                                          makeGlobalObject(3302, 3296, 362, 0, 10); // barrel
                                                          makeGlobalObject(3296, 3296, 362, 0, 10); // barrel
                                                          makeGlobalObject(3295, 3296, 362, 0, 10); // barrel
                                                          makeGlobalObject(3294, 3296, 362, 0, 10); // barrel
                                                          makeGlobalObject(3293, 3296, 362, 0, 10); // barrel
                                                          makeGlobalObject(3298, 3309, 362, 0, 10); // barrel
                                                          makeGlobalObject(3301, 3309, 362, 0, 10); // barrel
                                                          makeGlobalObject(3302, 3309, 362, 0, 10); // barrel
        """;

        Pattern pattern = Pattern.compile(
                "makeGlobalObject\\((\\d+),\\s*(\\d+),\\s*(\\d+),\\s*(-?\\d+),\\s*(\\d+)\\)"
        );

        Matcher matcher = pattern.matcher(input);

        while (matcher.find()) {

            int x = Integer.parseInt(matcher.group(1));
            int y = Integer.parseInt(matcher.group(2));
            int id = Integer.parseInt(matcher.group(3));
            int face = Integer.parseInt(matcher.group(4));
            int type = Integer.parseInt(matcher.group(5));

            System.out.println("new WorldObject2("+
                    id + "," +
                            x + "," +
                            y + "," +
                            "0," +
                            type + "," +
                            face+"),"
            );
        }
    }
}