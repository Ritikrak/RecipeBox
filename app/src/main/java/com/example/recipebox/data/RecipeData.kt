package com.example.recipebox.data

import com.example.recipebox.model.Ingredient
import com.example.recipebox.model.Instruction
import com.example.recipebox.model.Recipe

object RecipeData {
    val recipes: List<Recipe> = listOf(
        recipe("tart", "Lemon Meringue Tart", "Tart", "55 min", "https://images.unsplash.com/photo-1519915028121-7d3463d20b13?w=1000&auto=format&fit=crop&q=85", "A bright lemon curd tart crowned with toasted meringue.", "1 buttery tart shell|3 large eggs + 2 yolks|¾ cup lemon juice|1 cup sugar|3 egg whites|½ cup caster sugar", "Bake the tart shell until golden; cool completely.|Whisk yolks, lemon juice and half the sugar over gentle heat until thick. Pour into the shell.|Beat egg whites to soft peaks, then gradually add caster sugar until glossy.|Top the tart with meringue, toast until golden and chill before serving."),
        recipe("brownies", "Fudgy Chocolate Brownies", "Chocolate", "40 min", "https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=1000&auto=format&fit=crop&q=85", "Deep chocolate brownies with soft, fudgy centers.", "170 g dark chocolate|115 g unsalted butter|1 cup sugar|2 eggs|¾ cup flour|¼ cup cocoa|½ tsp flaky salt", "Heat oven to 175°C / 350°F and line an 8-inch pan.|Melt chocolate and butter. Whisk in sugar, then eggs one at a time.|Fold in flour, cocoa and salt just until combined.|Bake 23–27 minutes. Cool completely before slicing."),
        recipe("pavlova", "Summer Berry Pavlova", "Meringue", "1 hr 20 min", "https://images.unsplash.com/photo-1488477181946-6428a0291777?w=1000&auto=format&fit=crop&q=85", "Crisp meringue, softly whipped cream and fresh summer berries.", "4 egg whites|1 cup superfine sugar|1 tsp cornflour|1 tsp white vinegar|1 cup heavy cream|2 cups fresh berries", "Heat oven to 120°C / 250°F. Whip egg whites to soft peaks.|Add sugar gradually and beat until thick and glossy.|Fold in cornflour and vinegar. Shape into a nest on a lined tray.|Bake 75 minutes. Cool in the switched-off oven, then top with cream and berries."),
        recipe("cheesecake", "Vanilla Bean Cheesecake", "Cheesecake", "1 hr 15 min", "https://images.unsplash.com/photo-1524351199678-941a58a3df50?w=1000&auto=format&fit=crop&q=85", "Creamy vanilla cheesecake over a buttery biscuit crust.", "200 g digestive biscuits|90 g melted butter|600 g cream cheese|¾ cup sugar|3 eggs|1 vanilla bean|¾ cup sour cream", "Press crushed biscuits and butter into a springform tin; chill 15 minutes.|Beat cream cheese and sugar smooth. Add eggs one at a time, then vanilla and sour cream.|Pour over the crust and bake at 160°C / 320°F in a water bath for 55 minutes.|Cool with the oven door ajar, then chill at least 4 hours."),
        recipe("chocolate-cake", "Chocolate Cake", "Cake", "1 hr", "https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=1000&auto=format&fit=crop&q=85", "A tender cocoa layer cake finished with chocolate frosting.", "2 cups flour|¾ cup cocoa powder|1¾ cups sugar|2 eggs|1 cup buttermilk|½ cup oil|1 cup hot coffee", "Whisk flour, cocoa, sugar, baking soda and salt.|Add eggs, buttermilk and oil. Mix smooth, then carefully add hot coffee.|Divide between two greased pans and bake at 175°C / 350°F for 30–35 minutes.|Cool completely, layer and frost with chocolate buttercream."),
        recipe("strawberry-cheesecake", "Strawberry Cheesecake", "Cheesecake", "1 hr 10 min", "https://images.unsplash.com/photo-1533134242443-d4fd215305ad?w=1000&auto=format&fit=crop&q=85", "Classic baked cheesecake topped with a bright strawberry finish.", "200 g graham crackers|90 g melted butter|600 g cream cheese|¾ cup sugar|3 eggs|1 tsp vanilla|1 cup strawberry compote", "Press crushed crackers and butter into a springform pan.|Beat cream cheese and sugar smooth. Add eggs one at a time, then vanilla.|Pour over the crust and bake at 160°C / 320°F for about 55 minutes.|Cool and chill until set. Spoon strawberry compote over the top."),
        recipe("tiramisu", "Tiramisu", "No-bake", "35 min + chill", "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=1000&auto=format&fit=crop&q=85", "Espresso-soaked ladyfingers layered with mascarpone cream.", "250 g mascarpone|3 eggs, separated|½ cup sugar|1 cup cooled espresso|24 ladyfingers|2 tbsp cocoa powder", "Whisk egg yolks and sugar until pale, then fold in mascarpone.|Whip egg whites to soft peaks and fold gently into the cream.|Dip ladyfingers briefly in espresso and layer with the mascarpone mixture.|Dust with cocoa and refrigerate at least 4 hours."),
        recipe("mango-pudding", "Mango Pudding", "Pudding", "20 min + chill", "https://images.unsplash.com/photo-1517093157656-b9eccef91cb1?w=1000&auto=format&fit=crop&q=85", "Silky mango and coconut pudding served chilled.", "2 ripe mangoes|1 cup coconut milk|¼ cup sugar|2 tsp gelatin|¼ cup cold water|Fresh mango", "Bloom gelatin in cold water for 5 minutes.|Blend mango, coconut milk and sugar until smooth.|Warm a little puree and stir in gelatin until dissolved.|Mix into remaining puree, portion into cups and chill until set."),
        recipe("gulab-jamun", "Gulab Jamun", "Indian Sweets", "50 min", "https://upload.wikimedia.org/wikipedia/commons/c/c1/Gulab-jamun-wallpaper-1.jpg", "Golden milk dumplings soaked in fragrant cardamom syrup.", "1 cup milk powder|¼ cup flour|2 tbsp ghee|¼ cup milk|1½ cups sugar|4 cardamom pods|Oil for frying", "Simmer sugar, water and crushed cardamom into a light syrup.|Mix milk powder, flour and ghee. Add milk gradually to make a soft dough.|Roll into smooth balls and fry over low heat until deep golden.|Soak warm dumplings in syrup for at least 30 minutes.", "Photo by Sapra5379 · CC BY-SA 4.0", "https://commons.wikimedia.org/wiki/File:Gulab-jamun-wallpaper-1.jpg"),
        recipe("chocolate-mousse", "Chocolate Mousse", "Chocolate", "25 min + chill", "https://images.unsplash.com/photo-1481391319762-47dff72954d9?w=1000&auto=format&fit=crop&q=85", "Airy dark chocolate mousse with a rich, silky finish.", "200 g dark chocolate|3 eggs, separated|2 tbsp sugar|¾ cup heavy cream|Pinch of salt|Shaved chocolate", "Melt chocolate gently and cool until just warm.|Whip cream to soft peaks. In another bowl, beat egg whites and sugar to glossy peaks.|Fold yolks into chocolate, then gently fold in cream and egg whites.|Spoon into glasses and chill 3 hours. Garnish with shaved chocolate."),
        recipe("donuts", "Donuts", "Pastry", "2 hr", "https://images.unsplash.com/photo-1551024506-0bccd828d307?w=1000&auto=format&fit=crop&q=85", "Soft, freshly fried rings with a simple vanilla glaze.", "3 cups flour|2¼ tsp instant yeast|¾ cup warm milk|¼ cup sugar|1 egg|4 tbsp softened butter|Vanilla glaze", "Mix flour, yeast, milk, sugar and egg. Knead in butter until smooth.|Cover and let rise until doubled, about 1 hour.|Cut rings, proof 30 minutes, then fry at 175°C / 350°F until golden.|Drain, cool slightly and dip in vanilla glaze."),
        recipe("caramel-custard", "Caramel Custard", "Custard", "1 hr + chill", "https://images.unsplash.com/photo-1470324161839-ce2bb6fa6bc3?w=1000&auto=format&fit=crop&q=85", "Smooth baked custard with a glossy caramel sauce.", "½ cup sugar for caramel|2 cups whole milk|3 eggs|⅓ cup sugar|1 tsp vanilla|Pinch of salt", "Melt caramel sugar until amber and pour into ramekins.|Warm milk. Whisk eggs, sugar, vanilla and salt; slowly whisk in the milk.|Strain into ramekins and place in a hot water bath.|Bake at 160°C / 325°F until just set. Chill, then turn out."),
        recipe("apple-pie", "Apple Pie", "Pie", "1 hr 20 min", "https://thumb.wikimedia.org/wikipedia/commons/thumb/2/2f/Apple_pie_14.jpg/1280px-Apple_pie_14.jpg", "Warm cinnamon apples baked inside a flaky golden crust.", "2 pie crusts|6 tart apples, peeled and sliced|½ cup brown sugar|2 tbsp flour|1 tsp cinnamon|1 tbsp lemon juice|1 tbsp butter", "Toss apples with brown sugar, flour, cinnamon and lemon juice.|Fill a pie dish lined with one crust and dot with butter.|Cover with the second crust, crimp edges and cut vents.|Bake at 190°C / 375°F for 50–60 minutes until golden and bubbling.", "Photo by Shisma · CC BY 4.0", "https://commons.wikimedia.org/wiki/File:Apple_pie_14.jpg"),
        recipe("blueberry-muffins", "Blueberry Muffins", "Muffins", "35 min", "https://images.unsplash.com/photo-1607958996333-41aef7caefaa?w=1000&auto=format&fit=crop&q=85", "Bakery-style muffins bursting with juicy blueberries.", "2 cups flour|¾ cup sugar|2 tsp baking powder|2 eggs|½ cup milk|⅓ cup neutral oil|1½ cups blueberries", "Heat oven to 190°C / 375°F and line a muffin tin.|Whisk flour, sugar and baking powder. Separately mix eggs, milk and oil.|Combine wet and dry ingredients, then gently fold in blueberries.|Divide into cups and bake 18–22 minutes until golden."),
        recipe("vanilla-ice-cream", "Vanilla Ice Cream", "Frozen", "30 min + freeze", "https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=1000&auto=format&fit=crop&q=85", "Rich homemade vanilla custard ice cream.", "2 cups heavy cream|1 cup whole milk|¾ cup sugar|5 egg yolks|1 vanilla bean|Pinch of salt", "Warm cream, milk and vanilla until steaming; remove from heat.|Whisk yolks and sugar. Slowly whisk in warm cream to temper.|Return to pan and stir over low heat until custard coats a spoon. Chill completely.|Churn until thick, then freeze until scoopable.")
    )

    private fun recipe(
        id: String,
        title: String,
        category: String,
        cookingTime: String,
        imageUrl: String,
        description: String,
        ingredients: String,
        instructions: String,
        imageAttribution: String? = null,
        imageAttributionUrl: String? = null
    ) = Recipe(
        id = id,
        title = title,
        description = description,
        category = category,
        cookingTime = cookingTime,
        servings = 8,
        imageUrl = imageUrl,
        ingredients = ingredients.split('|').map { Ingredient(it.trim()) },
        instructions = instructions.split('|').mapIndexed { index, text -> Instruction(index + 1, text.trim()) },
        imageAttribution = imageAttribution,
        imageAttributionUrl = imageAttributionUrl
    )
}

